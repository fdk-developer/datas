import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        LocalDate localDate1 = LocalDate.now();

        DateTimeFormatter formatarData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(localDate1);
        System.out.println(formatarData.format(localDate1));

        var strData = "22/12/2015";
        System.out.println(LocalDate.parse(strData, formatarData));

        // adicionar 10 dias a data atual
        System.out.println(LocalDate.now().plus(10, ChronoUnit.DAYS));

        // adicionar 10 dias a nossa data
        System.out.println(localDate1.plusDays(10));

        System.out.println(localDate1.getMonth());

        // ---------------------------------------

        LocalTime horaLocal = LocalTime.now();
        System.out.println(horaLocal);

        // hora formatada
        DateTimeFormatter formater1 = DateTimeFormatter.ofPattern("hh:mm:ss");
        System.out.println(formater1.format(horaLocal));

        // -------------------------------------

        DateTimeFormatter formatter2 = DateTimeFormatter.ISO_DATE_TIME;
        LocalDateTime localDateTime1 = localDate1.atTime(horaLocal);

        Date date = new Date();
        Calendar calendario = Calendar.getInstance();
        calendario.setTime(date);
        ZoneId zoneId = calendario.getTimeZone().toZoneId();
        LocalDateTime localDate2 = LocalDateTime.ofInstant(calendario.toInstant(), zoneId);
        System.out.println(localDate2);

        System.out.println(Duration.between(localDate2, localDateTime1).toMillis());


        // -------------------------------------------------------------------
        // Trabalhando com OffSetDateTime
        LocalDate locaDate = LocalDate.now();
        LocalTime localTime = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
        LocalDateTime localDateTime = localDate1.atTime(localTime);
        OffsetDateTime offSetDateTime = OffsetDateTime.now();

        System.out.println(offSetDateTime);
        System.out.println(offSetDateTime.getMonth());
        System.out.println(offSetDateTime.plus(2, ChronoUnit.DAYS));

        //offSetDateTime.isBefore();
        //offSetDateTime.isAfter();
        //offSetDateTime.isEqual();  compara data com diferentes timezones 1 hora aqui é igual a 3 horas em outro timezone
        //offSetDateTime.equals()   igualdade de objeto, data hora igual e offset tambem.










    }
}