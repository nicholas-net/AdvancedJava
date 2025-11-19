package edu.wgu.d387_sample_code.time;

import javax.print.attribute.standard.MediaSize;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TimeConversion {

    public static String convertTime() {

        ZoneId zoneEastern = ZoneId.of("America/New_York");
        ZoneId zoneMountain = ZoneId.of("America/Denver");
        ZoneId zoneUTC = ZoneId.of("UTC");

        ZonedDateTime currentTime = ZonedDateTime.now();

        ZonedDateTime easternTime = currentTime.withZoneSameInstant(zoneEastern);
        ZonedDateTime mountainTime = currentTime.withZoneSameInstant(zoneMountain);
        ZonedDateTime  UTC = currentTime.withZoneSameInstant(zoneUTC);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        return easternTime.format(formatter) + " EST | \n" + mountainTime.format(formatter) + " MT | \n" + UTC.format(formatter) + " UTC";

    }

}
