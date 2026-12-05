# Online Recruitment System

A BOSS-style online job recruitment platform built with **JSP + Servlet + JDBC + MySQL**, deployed on Tomcat 9.

## Features

**Job seekers**
- Register / log in, maintain a profile (school, major, skills, self-introduction)
- Search jobs by keyword / city / category, view job details
- Apply to jobs (duplicate applications are blocked), favorite jobs, track application status
- Ask questions on a job's Q&A board

**Companies**
- Register / log in, maintain company info
- Publish, edit (including online/offline), and delete jobs
- Review received applications and update their status (viewed / interview invited / rejected)
- Reply to candidate questions — a company can only reply to questions on its own jobs

**General**
- Home page ranks popular jobs by application count
- Passwords stored as MD5 digests; UTF-8 encoding filter across the app

## Tech stack

- Java (Servlet / JSP, `javax` namespace), Tomcat 9
- MySQL 8, JDBC (mysql-connector-j included under `WebContent/WEB-INF/lib`)
- Front end: HTML / CSS / JavaScript, responsive layout

## Project layout

```
src/com/recruit/
  servlet/   request handlers (login, jobs, applications, favorites, Q&A, ...)
  dao/       data access objects
  model/     User, Job, Application, Favorite, Message
  filter/    EncodingFilter
  util/      DBUtil, PasswordUtil
WebContent/  JSP pages + WEB-INF/web.xml
recruit.sql  schema + seed data (users, jobs, applications, favorites, messages)
```

## Quick start

1. Create the database and seed it: run `recruit.sql` in MySQL.
2. Adjust the JDBC settings in `src/com/recruit/util/DBUtil.java` if your local MySQL credentials differ (defaults are for local development).
3. Deploy the project to Tomcat 9 and open `http://localhost:8080/<context>/`.

Demo accounts (password `123456` for all): job seekers `zhangsan`, `lisi`; companies `xingchen_hr`, `yunfan_hr`.
