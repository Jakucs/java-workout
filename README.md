FitnessClub

stores members
can search for members by equipment used
can search for members by membership type and minimum total workout time (in minutes)

Functional requirements:

The system can add a member to the FitnessClub platform.
The system can check if a specific member exists.
The system can search for members by equipment.
The system can search for members by membership type and minimum total workout time (in minutes).

Design requirements:

Members must be stored in a collection (List) of Member.
The class must validate input parameters (e.g., non-null members, valid search criteria).
The class must not allow null members to be added.


Member

name
membership type
stores workouts

Functional requirements:

The member can register with only a name (no membership yet).
The member can register with a name and membership type (just joined).
The member can register with a name, membership type, and workouts (regular member).
The member can change their name later.
The system can retrieve a specific member's name.
The member can change their membership type later.
The system can retrieve a specific member's membership type.
The member can add a workout.
The system can view (in a non-modifiable way) a specific member's workouts.
The system can retrieve a specific member's total workout time in minutes.
The system can determine if a member has used a specific piece of equipment.

Design requirements:

The member's name must be a String.
The member's membership type must be a Membership enum.
The member's workouts must be stored in a collection (List or Set).


Workout

date
duration spent (in minutes)
stores equipment

Functional requirements:

The member can add a workout with a date, duration in minutes, and associated equipment (completed workout).
The member can add a workout with only a date (workout in progress).
The system can retrieve the date of a workout.
The system can retrieve the duration (in minutes) of a workout.
The system can retrieve the equipment used in a workout.
The member can set the duration (in minutes) of a workout later.
The member can get the duration (in minutes) of a workout.
The member can add a piece of equipment to a workout later.

Design requirements:

The date must be represented as a date type (e.g., LocalDate).
The duration must be represented as an integer (minutes).
The equipment must be stored in a unique collection of Equipment enum.


Membership

basic
premium
vip
student

Functional requirements:

The member must be able to set their membership type as one of the following: basic, premium, vip, or student.

Design requirements:

The Membership must be represented as an enum.
The name of the membership type must be uppercase.


Equipment

Treadmill
Dumbbell
Barbell
Rower

Functional requirements:

The member must be able to assign equipment such as Treadmill, Dumbbell, Barbell, or Rower.

Design requirements:

The Equipment must be represented as an enum.
The name of the equipment must be uppercase.
