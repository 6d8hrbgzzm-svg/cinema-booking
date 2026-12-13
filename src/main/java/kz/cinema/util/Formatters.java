package kz.cinema.util;
import java.text.NumberFormat;import java.util.Locale;
public final class Formatters {private Formatters(){}public static String money(double amount){return NumberFormat.getNumberInstance(Locale.forLanguageTag("kk-KZ")).format(amount)+" ₸";}}
