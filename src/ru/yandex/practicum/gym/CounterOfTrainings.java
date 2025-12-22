package ru.yandex.practicum.gym;

public class CounterOfTrainings extends Coach {
    private int count;

    public CounterOfTrainings(Coach coach, int count) {
        super(coach.surname, coach.name, coach.middleName);
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return "Тренер: " + surname + " " + name + " " + middleName + " = " + count;
    }
}
