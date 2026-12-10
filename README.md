# Blood-Donation-System

A Java Swing desktop app for managing blood donors, backed by MySQL. Admins log in, then add, update, delete, list and search donors. They can also find donors who are eligible to give again: those whose last donation was at least 4 months before a chosen date.

## Features

- **Login and registration:** admin accounts are stored in the `admin` table. Each successful login is written to the `record` table.
- **Donors menu:** Add, Update, Delete and Details (lists all donors).
- **Search menu:**
  - *SearchByGroup:* lists donors with a given blood group.
  - *AvailableDonors:* lists donors whose last donation was at least 4 months before the date you enter.
- **Last Login Record:** shows the most recent login. It has no menu entry; run `blood.RecordForm` directly.

## Workflow

### Application flow

```mermaid
flowchart TD
    Start([Start app: LoginForm]) --> Login[Login screen]
    Login -- Create --> Reg[Registration form]
    Reg -- Register --> AdminDB[(admin table)]
    Reg -. closes .-> Login
    Login -- Login --> Check{Username and password<br/>match a row in admin?}
    Check -- No --> Err[Error: Wrong username or password] --> Login
    Check -- Yes --> Rec[(record table:<br/>username + login time)]
    Rec --> Home[Home window]
    Login -- Exit --> Quit([Confirm and quit])

    Home --> Donors[Donors menu]
    Home --> Search[Search menu]
    Home --> HExit[Exit] --> Quit

    Donors --> Add[Add donor]
    Donors --> Upd[Update donor]
    Donors --> Del[Delete donor]
    Donors --> Det[Donor details]
    Search --> ByGroup[Search by blood group] --> Res[Search results]
    Search --> Avail[Available donors] --> ARes[Available donor list]

    Add & Upd & Del & Det & Res & ARes <--> DonorDB[(adddonor table)]
```

### Step by step

1. **Start the app.** `LoginForm` opens first.
2. **Create an admin account (first time only).** Click **Create**, fill in username, name, phone, address and password, then click **Register**. The account is saved in the `admin` table and the form closes.
3. **Log in.** Enter the username and password and click **Login**.
   - If they match an `admin` row, the login is recorded in the `record` table and the **Home** window opens.
   - If not, you see *"Wrong username or password"* and can try again.
4. **Manage donors** from the **Donors** menu:

   | Action | What you enter | What happens |
   |---|---|---|
   | **Add** | Name, blood group, last donation date (`yyyy-mm-dd`), phone (optional) | Inserts a new donor |
   | **Details** | Nothing | Lists every donor. Click **Refresh** to reload. |
   | **Update** | Current name, blood group and phone, plus the new values | Updates the donor that matches all three current values |
   | **Delete** | Name, plus blood group *or* phone | Deletes by name + phone if a phone is given, otherwise by name + blood group |
5. **Find blood** from the **Search** menu:
   - **SearchByGroup:** pick a blood group (e.g. `A+`) to list matching donors with phone and last donation date.
   - **AvailableDonors:** enter a date (`yyyy-mm-dd`) to list donors whose last donation was at least 4 months before it, meaning they can donate again.
6. **Exit** from the Home menu or the login screen. You are asked to confirm before the app closes.

### Data flow

| Screen | Table | Operation |
|---|---|---|
| Registration | `admin` | `INSERT` |
| Login | `admin`, `record` | `SELECT` to check the password, `INSERT` to log the login |
| Add / Update / Delete donor | `adddonor` | `INSERT` / `UPDATE` / `DELETE` |
| Donor details, searches | `adddonor` | `SELECT` |
| Last login record | `record` | `SELECT` (latest row) |

Every screen opens its own connection through `Db.connect()`, which reads `db.properties`. All queries use `PreparedStatement` parameters.

## Screenshots

| Login | Registration |
|---|---|
| ![Login](screenshots/01-login.png) | ![Registration](screenshots/02-registration.png) |

| Home | Add Donor |
|---|---|
| ![Home](screenshots/03-home.png) | ![Add Donor](screenshots/04-add-donor.png) |

| Donor Details | Update Donor |
|---|---|
| ![Donor Details](screenshots/05-donor-details.png) | ![Update Donor](screenshots/09-update-donor.png) |

| Delete Donor | Search Blood |
|---|---|
| ![Delete Donor](screenshots/10-delete-donor.png) | ![Search Blood](screenshots/06-search-blood.png) |

| Search Results | Available Donors |
|---|---|
| ![Search Results](screenshots/07-search-results.png) | ![Available Donors](screenshots/08-available-donors.png) |

| Last Login Record |
|---|
| ![Last Login Record](screenshots/11-last-login.png) |

## Requirements

- JDK 17 or newer
- MySQL 8
- MySQL Connector/J, included in `blood/lib/`

## Setup

1. **Create the database.** The column types below are a working minimum; the code only depends on the table and column names.

   ```sql
   CREATE DATABASE bloodbank;
   USE bloodbank;

   CREATE TABLE admin (
     username VARCHAR(50) PRIMARY KEY,
     name     VARCHAR(100),
     phone    VARCHAR(20),
     address  VARCHAR(255),
     password VARCHAR(255) NOT NULL
   );

   CREATE TABLE adddonor (
     name         VARCHAR(100) NOT NULL,
     bloodgroup   VARCHAR(5)   NOT NULL,
     donationdate DATE         NOT NULL,
     phone        VARCHAR(20)
   );

   CREATE TABLE record (
     username  VARCHAR(50) NOT NULL,
     logintime DATETIME    NOT NULL
   );
   ```

2. **Configure the connection.** Copy `blood/src/blood/db.properties.example` to `blood/src/blood/db.properties` and set your MySQL user and password. Git ignores `db.properties`, so your password is never committed.

3. **Run it.**
   - *Eclipse:* import `blood/` as an existing project and run `blood.LoginForm`.
   - *Command line* (from the `blood/` folder; on macOS/Linux use `:` instead of `;` in the classpath):

     ```sh
     javac -d bin -cp "lib/*" src/blood/*.java
     cp src/blood/*.png src/blood/*.jpg src/blood/db.properties bin/blood/
     java -cp "bin;lib/*" blood.LoginForm
     ```

## Project structure

```
blood/
  lib/                 MySQL Connector/J
  src/blood/
    LoginForm.java     entry point
    HomeForm.java      main window with Donors / Search / Exit menus
    Db.java            opens connections using db.properties
    *Form.java         one window per feature
    *.png, *.jpg       icons and backgrounds
screenshots/           images used in this README
```

## Known limitations

- Admin passwords are stored in plain text.
- Anyone who can open the app can create an admin account from the login screen.
