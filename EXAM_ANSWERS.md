# LICEO RIDE - Semi-Final Laboratory Exam Answers

Name:
Section:

## Question 1
Why is the list in RideManager typed ArrayList<Ride> and not ArrayList<Jeepney>?

Your answer:
    The list in RideManager is typed ArrayList<Ride> because typing ArrayList<Jeepney> would exclude the other
rides of Taxi and Tricycle. Typing ArrayList<Ride> means it can use the subclasses under Ride, which includes
all of Jeepney, Taxi, and Tricycle.

## Question 2
In showStudentDiscounts(), why must you check instanceof before the cast?

Your answer:
    You must check instanceof before the cast in showStudentDiscounts() because it will check upon running
if the class or object you're running is applicable with the StudentDiscount. If it's not it will crash and
throw ClassCastException.