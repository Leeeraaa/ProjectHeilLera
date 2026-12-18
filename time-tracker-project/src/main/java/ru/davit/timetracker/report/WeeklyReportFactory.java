package ru.davit.timetracker.report;

public class WeeklyReportFactory extends ReportFactory {
    @Override
    public ReportStrategy createStrategy() { return new WeeklyReportStrategy(); }
}
