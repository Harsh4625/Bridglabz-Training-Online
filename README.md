# Bridglabz-Training-Online
# Java Practice Questions

Simple Java solutions using plain loops, one file per question.

## Q1. Six-Month Electricity Average and Peak-Month Audit

File: `Q1_SixMonthElectricityAverage.java`

Homeowner Ananya reviews 6 months of electricity units: `[180, 220, 195, 310, 275, 200]`. Print the 6-month average usage, identify which month number (1-based) hit the highest usage, and count how many months went above the average.

Sample output:

```text
6-Month Average : 230.0 units
Peak Month : Month 4 (310 units)
Above-Average Mos : 2
```

## Q2. Weekly Temperature Sensor First Danger Spike Halt

File: `Q2_WeeklyTemperatureSensor.java`

Inside a cold-storage room, sensor readings should remain at or below 8 C. Walk through the readings `[4, -15, 6, 9, 7, 11]`, ignore glitch values below -10 C, stop immediately on the first reading above 8 C and report its 1-based position, or print `All Safe` if there is no spike.

Sample output:

```text
Skipped Glitch : -15 C
Danger Spike Halted at Reading #4 (9 C)
```

## Q3. Student Subject Marks 3x3 Group-Average Grid

File: `Q3_StudentSubjectMarksGrid.java`

Teacher Kavita keeps marks for 3 students across 3 subjects (Math, Science, English) in a 3-by-3 table: S1 `[80, 70, 90]`, S2 `[60, 80, 70]`, S3 `[100, 90, 80]`. Print every student's individual average (row-wise) and the group average for each subject (column-wise).

Sample output:

```text
Student 1 Avg: 80.0
Student 2 Avg: 70.0
Student 3 Avg: 90.0
Subject 1 Avg: 80.0
Subject 2 Avg: 80.0
Subject 3 Avg: 80.0
```

## Q4. Roll Number Batch Frequency Tally Board

File: `Q4_RollNumberBatchFrequency.java`

At SportsMeet check-in, coach Vikram collects team jersey tags `[3, 1, 3, 2, 1, 3, 4]`. Count exactly how many players wear each jersey number, printing each distinct number only once, in arrival order, as `<tag> -> <count> player(s)`.

Sample output:

```text
3 -> 3 player(s)
1 -> 2 player(s)
2 -> 1 player(s)
4 -> 1 player(s)
```

## Q5. Parcel Conveyor Missing Sequence Number Spotter

File: `Q5_ParcelConveyorMissingSequence.java`

At DispatchHub, numbered box seals should run consecutively from 1 through 6, but one seal slipped off the line: `[1, 2, 4, 5, 6]`. Compute the expected sum of 1..6 using `N * (N + 1) / 2` where `N = length + 1`, subtract the actual sum of the scanned seals, and print the missing seal number.

Sample output:

```text
Missing Seal Number: 3
```

## Run a file

```bash
javac Q1_SixMonthElectricityAverage.java
java Q1_SixMonthElectricityAverage
```

Replace the file and class name with the question you want to run.
Sample output:
Missing Seal Number: 3
Run a file
javac Q1_SixMonthElectricityAverage.java
java Q1_SixMonthElectricityAverage
Replace the file and class name with the question you want to run.
