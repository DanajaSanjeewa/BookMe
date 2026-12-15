package com.maxcoolsoft.bookme.util;

import java.time.LocalDate;
import java.util.List;

public class DateHelper {

    public static List<LocalDate> getDatesFromDateRange(String StartDate, String EndDate){
        List<LocalDate> allDates = LocalDate.of(
                        Integer.parseInt(StartDate.split("-")[0]),
                        Integer.parseInt(StartDate.split("-")[1]),
                        Integer.parseInt(StartDate.split("-")[2]))
                .datesUntil(LocalDate.of(
                                Integer.parseInt(EndDate.split("-")[0]),
                                Integer.parseInt(EndDate.split("-")[1]),
                                Integer.parseInt(EndDate.split("-")[2]))
                        .plusDays(1)).toList();
        return allDates;
    }
}
