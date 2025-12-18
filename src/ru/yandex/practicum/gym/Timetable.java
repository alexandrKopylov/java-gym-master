package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        TreeMap<TimeOfDay, List<TrainingSession>> treeMapTrainingsForDay = timetable.get(dayOfWeek);
        if (Objects.isNull(treeMapTrainingsForDay)){
            treeMapTrainingsForDay =new TreeMap<>();
            timetable.put(dayOfWeek, treeMapTrainingsForDay);
        }

        List<TrainingSession> listTrainingForTime = treeMapTrainingsForDay.get(timeOfDay);
        if (Objects.isNull(listTrainingForTime)) {
            listTrainingForTime = new ArrayList<>();
            treeMapTrainingsForDay.put(timeOfDay, listTrainingForTime );
        }
        listTrainingForTime.add(trainingSession);
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.getOrDefault(dayOfWeek, new TreeMap<>());
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingForDay = timetable.getOrDefault(dayOfWeek, new TreeMap<>());
        if (trainingForDay.isEmpty()) {
            return new ArrayList<>();
        }
        return trainingForDay.getOrDefault(timeOfDay, new ArrayList<>());
    }
}