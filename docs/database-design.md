Database Design

You could end up with something like:

Company
   |
   +-- JobApplication
   |      |
   |      +-- TimelineEvent
   |      +-- Interview
   |      +-- ResumeVersion
   |
   +-- Recruiter

Interview
   |
   +-- LearningTask
   |
   +-- InterviewQuestion

LearningTask
   |
   +-- Skill
