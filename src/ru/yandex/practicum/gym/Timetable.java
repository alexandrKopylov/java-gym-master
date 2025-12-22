package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        TreeMap<TimeOfDay, List<TrainingSession>> treeMapTrainingsForDay = timetable.get(dayOfWeek);
        if (Objects.isNull(treeMapTrainingsForDay)) {
            treeMapTrainingsForDay = new TreeMap<>();
            timetable.put(dayOfWeek, treeMapTrainingsForDay);
        }

        List<TrainingSession> listTrainingForTime = treeMapTrainingsForDay.get(timeOfDay);
        if (Objects.isNull(listTrainingForTime)) {
            listTrainingForTime = new ArrayList<>();
            treeMapTrainingsForDay.put(timeOfDay, listTrainingForTime);
        }
        listTrainingForTime.add(trainingSession);
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.getOrDefault(dayOfWeek, new TreeMap<>());
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingForDay = timetable.get(dayOfWeek);
        if (Objects.isNull(trainingForDay)) {
            return new ArrayList<>();
        }
        List<TrainingSession> timeTrainingSessions = trainingForDay.get(timeOfDay);
        return Objects.isNull(timeTrainingSessions) ? new ArrayList<>() : timeTrainingSessions;
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> coachIntegerMap = new HashMap<>();

        for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
            TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDay = timetable.get(dayOfWeek);
            if (Objects.isNull(trainingsForDay)) {
                continue;
            }
            for (TimeOfDay timeOfDay : trainingsForDay.keySet()) {
                List<TrainingSession> trainingSessionList = trainingsForDay.get(timeOfDay);
                for (TrainingSession trainingSession : trainingSessionList) {
                    Coach coach = trainingSession.getCoach();
                    int count = coachIntegerMap.getOrDefault(coach, 0);
                    coachIntegerMap.put(coach, ++count);
                }
            }
        }

        List<CounterOfTrainings> counterOfTrainings = new ArrayList<>();
        for (Coach coach : coachIntegerMap.keySet()) {
            counterOfTrainings.add(new CounterOfTrainings(coach, coachIntegerMap.get(coach)));
        }
        counterOfTrainings.sort((o1, o2) -> o2.getCount() - o1.getCount());
        return counterOfTrainings;
    }
}