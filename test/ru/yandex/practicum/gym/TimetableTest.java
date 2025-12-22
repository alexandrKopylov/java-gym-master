package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        TreeMap<TimeOfDay, List<TrainingSession>> trainingsForMonday = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, trainingsForMonday.keySet().size());

        List<TrainingSession> trainingsForTime = trainingsForMonday.get(new TimeOfDay(13, 0));
        Assertions.assertEquals(1, trainingsForTime.size());

        //Проверить, что за вторник не вернулось занятий
        TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDayTuesday = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertEquals(0, trainingsForDayTuesday.keySet().size());

        Group groupYoga = new Group("Йога", Age.ADULT, 60);
        Coach coachYoga = new Coach("Cтепанова", "Алёна", "Федоровна");
        TrainingSession TrainingSessionYoga = new TrainingSession(groupYoga, coachYoga,
                DayOfWeek.FRIDAY, new TimeOfDay(19, 0));
        timetable.addNewTrainingSession(TrainingSessionYoga);
        Group groupFitness = new Group("Фитнес", Age.ADULT, 60);
        Coach coachFitness = new Coach("Иванов", "Александр", "Олегович");
        TrainingSession TrainingSessionFitness = new TrainingSession(groupFitness, coachFitness,
                DayOfWeek.FRIDAY, new TimeOfDay(10, 0));
        timetable.addNewTrainingSession(TrainingSessionFitness);

        //Проверить, что в пятницу  занимаются 2 группы
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionsFriday = timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY);
        Assertions.assertEquals(2, trainingSessionsFriday.size());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        TreeMap<TimeOfDay, List<TrainingSession>> trainingsForMonday = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, trainingsForMonday.keySet().size());

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        TreeMap<TimeOfDay, List<TrainingSession>> trainingsForThursday = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        TimeOfDay[] timeOfDaysActual = trainingsForThursday.keySet().toArray(new TimeOfDay[2]);
        TimeOfDay[] timeOfDaysExpected = {new TimeOfDay(13, 0), new TimeOfDay(20, 0)};
        Assertions.assertArrayEquals(timeOfDaysExpected, timeOfDaysActual);

        // Проверить, что за вторник не вернулось занятий
        TreeMap<TimeOfDay, List<TrainingSession>> trainingsForTuesday = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertEquals(0, trainingsForTuesday.keySet().size());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        List<TrainingSession> trainingSessionsMondayAndTime1300 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        Assertions.assertEquals(1, trainingSessionsMondayAndTime1300.size());

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        List<TrainingSession> trainingSessionsMondayAndTime1400 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        Assertions.assertEquals(0, trainingSessionsMondayAndTime1400.size());

        Group groupYoga = new Group("Йога", Age.ADULT, 60);
        Coach coachYoga = new Coach("Cтепанова", "Алёна", "Федоровна");
        TrainingSession TrainingSessionYoga = new TrainingSession(groupYoga, coachYoga,
                DayOfWeek.FRIDAY, new TimeOfDay(19, 0));
        timetable.addNewTrainingSession(TrainingSessionYoga);
        Group groupFitness = new Group("Фитнес", Age.ADULT, 60);
        Coach coachFitness = new Coach("Иванов", "Александр", "Олегович");
        TrainingSession TrainingSessionFitness = new TrainingSession(groupFitness, coachFitness,
                DayOfWeek.FRIDAY, new TimeOfDay(19, 0));
        timetable.addNewTrainingSession(TrainingSessionFitness);
        //Проверить, что в пятниу в 19:00  в одно время, занимаются 2 группы
        List<TrainingSession> trainingSessionsFriday1900 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.FRIDAY, new TimeOfDay(19, 0));
        Assertions.assertEquals(2, trainingSessionsFriday1900.size());

    }

    @Test
    void testGetSortCoachForCountTraningSessions() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coach2 = new Coach("Сидоров", "Василий", "Петрович");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        Group groupChild2 = new Group("йега для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession2 = new TrainingSession(groupChild2, coach2,
                DayOfWeek.MONDAY, new TimeOfDay(11, 0));
        TrainingSession thursdayChildTrainingSession2 = new TrainingSession(groupChild2, coach2,
                DayOfWeek.THURSDAY, new TimeOfDay(11, 0));
        TrainingSession saturdayChildTrainingSession2 = new TrainingSession(groupChild2, coach2,
                DayOfWeek.SATURDAY, new TimeOfDay(11, 0));
        timetable.addNewTrainingSession(mondayChildTrainingSession2);
        timetable.addNewTrainingSession(thursdayChildTrainingSession2);
        timetable.addNewTrainingSession(saturdayChildTrainingSession2);

        List<CounterOfTrainings> list = timetable.getCountByCoaches();

        // проверка что вернулось 2 тренера
        Assertions.assertEquals(2, list.size());

        // проверка на то,  что у первого  тренера число занятий равно 4
        Assertions.assertEquals(4, list.get(0).getCount());

        // проверка на то,  что у второго  тренера число занятий равно 3
        Assertions.assertEquals(3, list.get(1).getCount());

        // проверка на то,  что у первого тренера ФИО : Васильев Николай Сергеевич
        Assertions.assertEquals("Васильев", list.get(0).getSurname());
        Assertions.assertEquals("Николай", list.get(0).getName());
        Assertions.assertEquals("Сергеевич", list.get(0).getMiddleName());

        // проверка на то,  что у второго тренера ФИО : Сидоров Василий Петрович
        Assertions.assertEquals("Сидоров", list.get(1).getSurname());
        Assertions.assertEquals("Василий", list.get(1).getName());
        Assertions.assertEquals("Петрович", list.get(1).getMiddleName());
    }
}
