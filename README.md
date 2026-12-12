# FundForward – Review 2

A Java web-based academic crowdfunding demonstration built with Java 17, JSP, Jakarta Servlets, JDBC, MySQL, Maven and Apache Tomcat 10.1+.

## Implemented features
- User registration and login with PBKDF2 password hashing
- Session-based login and logout
- Campaign submission with PENDING status by default
- Admin approval/rejection workflow
- Public listing of approved campaigns
- Demo contributions and contribution history
- JDBC transaction for contribution history and campaign funding total
- Server-side rule: only APPROVED campaigns can receive contributions

**Important:** Contributions are academic demo records only. This project does not process real payments.

## Requirements
- JDK 17, Maven 3.8+
- MySQL 8+
- Apache Tomcat 10.1+

## Database setup
1. Run `database/schema.sql` in MySQL Workbench to create the normal `crowdfunding_db`.
2. Configure the app using `DB_URL`, `DB_USER`, and `DB_PASSWORD` environment variables.
3. Never commit credentials to GitHub.

For local development, the defaults are localhost MySQL, database `crowdfunding_db`, user `root`, and a blank password. Set environment variables for any other setup.

## Build and run
```bash
mvn clean package
```
Deploy `target/fundforward.war` to Tomcat 10.1+.

## Integration tests (Review 2)
The JUnit 5 integration tests use a separate MySQL database. They verify:
- A PENDING campaign cannot receive a contribution.
- A REJECTED campaign cannot receive a contribution.
- An APPROVED campaign records a contribution and updates `raised_amount`.
- If the contribution insert fails, the contribution history and `raised_amount` both remain unchanged.

Create a separate database named `crowdfunding_test`. Run the statements in `database/schema.sql` against that test database (change its first two lines to `CREATE DATABASE IF NOT EXISTS crowdfunding_test;` and `USE crowdfunding_test;`). Do not point tests at the live/production database.

Set these environment variables in the terminal before running tests:
- `TEST_DB_URL` — JDBC URL for `crowdfunding_test` (include your MySQL SSL options if required)
- `TEST_DB_USER`
- `TEST_DB_PASSWORD`

The application uses `TEST_DB_*` only when `TEST_DB_URL` is set, and checks that the database name contains `test`. Run:
```bash
mvn -Dtest=CampaignDAOIntegrationTest test
```
Then build the application:
```bash
mvn clean package
```
The tests create and remove their own test user, campaign, and contribution rows. They must be run only against the dedicated test database.

## Create an administrator account
1. Register a normal account through the website.
2. In your local demo database, promote that account:
```sql
UPDATE users SET role='ADMIN' WHERE email='your-email@example.com';
```
3. Log out and log in again so the role is refreshed in the session.

## Suggested demo flow
1. Register a normal user and an admin account.
2. Submit a campaign as the normal user.
3. Approve it as admin.
4. Record a demo contribution and open contribution history.
5. Show the campaign's updated `raised_amount` and contribution row in MySQL Workbench.

## Team contribution evidence
If this is a team submission, add each member's name, GitHub username, responsibility, and links to their actual commits, pull requests, or reviewed files. Only list work that can be verified in the repository history.

## Notes
- This is a classroom project, not a production crowdfunding/payment service.
- Add screenshots from your own successful local test run to the review presentation.
- Keep `target/`, IDE folders, personal database exports, and credentials out of Git.
