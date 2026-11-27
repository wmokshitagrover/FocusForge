package edu.focusforge.interfaces;

import java.time.LocalDate;

public interface Schedulable {
    void setDeadline(LocalDate deadline);
    int estimateDuration();
}
