package ru.davit.timetracker.report;

public class DailyReportFactory extends ReportFactory {
    @Override
    public ReportStrategy createStrategy() { return new DailyReportStrategy(); }
}
