Version 1 - Basic Tracker

Each application has:

Company
Position
Location
Salary (optional)
Date Applied
Status

Status could be:

Saved
Applied
Recruiter Contact
Phone Screen
Technical Interview
Final Interview
Offer
Rejected
Withdrawn

This alone teaches CRUD.

Version 2 - Contacts

Each company can have multiple contacts.

Recruiter
--------
Name
Email
LinkedIn
Company
Notes

Example:

Jane Smith
Senior Recruiter

Talked on 7/10
Very friendly
Asked about Spring Boot experience

Now you're learning One-to-Many relationships.

Version 3 - Timeline

Every interaction becomes an event.

7/2 Applied

7/5 Recruiter emailed

7/9 Phone screen

7/15 Technical interview

7/17 Rejected

This becomes an activity feed.

Version 4 - Interview Notes

Each interview stores:

Date

Interview Type

Questions Asked

My Answers

Things I Missed

Follow-up Topics

Instead of:

Didn't know Spring Security.

Store:

Need to review:

JWT
OAuth2
CSRF
Version 5 - Learning Tracker

This is the part I really like.

Every interview can generate learning items.

Interview

↓

Question

↓

Knowledge Gap

↓

Learning Task

Example:

Question

Explain dependency injection.

↓

Didn't answer well.

↓

Study Spring DI

↓

Completed ✓

Now your interviews directly influence your study plan.

Version 6 - Statistics

Dashboard:

Applications: 84

Responses: 19

Interviews: 8

Offers: 1

Response Rate: 22%

Interview Rate: 9%

Charts:

Applications per week
Responses over time
Rejection reasons
Technologies requested
Version 7 - Skill Analytics

Every job posting mentions skills.

You tag them:

Java

Spring

Angular

AWS

Docker

Kafka

React

After 100 applications you can answer:

Which skills appear most often?

Example:

Spring Boot 91%

Docker 76%

AWS 72%

Angular 54%

Kubernetes 49%

Kafka 31%

That's actionable data for deciding what to learn next.

Version 8 - Resume Versions

Track which resume you used.

Resume A

Backend-focused

Java
Spring
SQL

↓

15% response rate
Resume B

Full-stack

Java
Angular
AWS

↓

31% response rate

Now you can see which version performs better.

Version 9 - AI Features

This is where you can demonstrate AI-assisted development skills.

For example:

Paste a job description → AI extracts the company, title, required skills, and salary if present.
Compare the job description to your resume and highlight missing skills.
Generate likely interview questions based on the posting.
Summarize interview notes into key takeaways.
Turn your "things I learned" notes into concrete study tasks.
