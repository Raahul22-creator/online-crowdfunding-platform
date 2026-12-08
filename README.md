# FundForward – Review 2

A Java web-based academic crowdfunding demonstration built with Java 17, JSP, Jakarta Servlets, JDBC, MySQL, Maven and Apache Tomcat 10.1+.

## Implemented features
- User registration and login
- Password hashing with PBKDF2 (passwords are not stored as plain text)
- Session-based login and logout
- Campaign submission (new campaigns start as PENDING)
- Admin approval/rejection workflow
- Public listing of approved campaigns
- Demo contribution recording and raised-amount update in one database transaction
- User contribution history
- Prepared statements and JSP output escaping using JSTL `c:out`

**Important:** Contributions are academic demo records only. This project does not process real payments.

## Requirements
- JDK 17
- Maven 3.8+
- MySQL 8+
- Apache Tomcat 10.1+
- MySQL Workbench (optional)

## Database setup
1. Start MySQL.
2. Open `database/schema.sql` in MySQL Workbench.
3. Execute the complete script. It creates `crowdfunding_db` and its three tables.

## Configure database
Defaults in `DBConnection.java` are:
- URL: `jdbc:mysql://localhost:3306/crowdfunding_db?useSSL=false&serverTimezone=UTC`
- User: `root`
- Password: blank

For a non-empty password, set environment variables before starting Tomcat:
- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`

Do not commit real passwords to GitHub.

## Build and run
From the project root:
```bash
mvn clean package
```
Copy `target/fundforward.war` into Tomcat's `webapps` folder and start Tomcat. Open:
`http://localhost:8080/fundforward/`

## Create an administrator account
1. Register a normal account through the website.
2. In MySQL Workbench, run this query using the email you registered:
```sql
UPDATE users SET role='ADMIN' WHERE email='your-email@example.com';
```
3. Log out and log in again so the new role is loaded into the session.
4. Open the Admin link or `/admin`.

Only do this for your own local demo database. Never expose an admin account publicly.

## Suggested demo flow
1. Register two accounts (one normal user and one to promote to ADMIN).
2. Promote one account using the SQL query above.
3. Log in as the normal user and submit a campaign.
4. Log in as ADMIN and approve the campaign.
5. Open Campaigns as the normal user and record a demo contribution.
6. Open My Contributions and verify the contribution history.
7. Verify the contribution row and updated `raised_amount` in MySQL Workbench.

## Testing checklist
- [ ] Registration succeeds with a new email.
- [ ] Duplicate email is rejected.
- [ ] Wrong password is rejected.
- [ ] Logout ends the session.
- [ ] Logged-out user cannot submit a campaign or contribute.
- [ ] New campaign appears as PENDING in the database.
- [ ] Non-admin cannot access `/admin`.
- [ ] Admin can approve/reject a pending campaign.
- [ ] Only APPROVED campaigns appear in the public list.
- [ ] Valid demo contribution creates a row and increases raised amount.
- [ ] Invalid or non-positive contribution is rejected.
- [ ] Contribution history shows the logged-in user's records.

Do not mark a test as passed until you run it locally.

## Database relationship summary
- `users` 1-to-many `campaigns` through `campaigns.creator_id`
- `users` 1-to-many `contributions` through `contributions.user_id`
- `campaigns` 1-to-many `contributions` through `contributions.campaign_id`

## Notes
- This is a classroom project starter, not a production crowdfunding/payment service.
- Add screenshots from your own successful local run to your review presentation.
- Keep `target/`, IDE folders, database exports with personal data, and credentials out of Git.
