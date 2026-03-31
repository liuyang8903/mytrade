package defpackage;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class be1 {
    private final List d(String str) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = new File(str).listFiles();
        if (listFiles == null) {
            return arrayList;
        }
        for (File file : listFiles) {
            String name = file.getName();
            k61.d(name, "getName(...)");
            if (vu2.w(name, ".log", false, 2, null)) {
                String name2 = file.getName();
                k61.d(name2, "getName(...)");
                String substring = name2.substring(0, file.getName().length() - 4);
                k61.d(substring, "substring(...)");
                if (new md2("\\d{8}").f(substring)) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    int charAt = ((substring.charAt(substring.length() - 4) - '0') * 10) + (substring.charAt(substring.length() - 3) - '0');
                    if (charAt > 0 && charAt <= 12) {
                        int i = charAt - 1;
                        sb.append(g(i));
                        sb.append(' ');
                        int charAt2 = ((substring.charAt(substring.length() - 2) - '0') * 10) + (substring.charAt(substring.length() - 1) - '0');
                        if (charAt2 > 0 && charAt2 <= 31) {
                            sb.append(charAt2);
                            sb.append(", ");
                            String substring2 = substring.substring(0, substring.length() - 4);
                            k61.d(substring2, "substring(...)");
                            sb.append(substring2);
                            sb2.append(charAt2);
                            sb2.append('.');
                            sb2.append(charAt);
                            sb2.append('.');
                            String substring3 = substring.substring(0, substring.length() - 4);
                            k61.d(substring3, "substring(...)");
                            sb2.append(substring3);
                            GregorianCalendar gregorianCalendar = new GregorianCalendar(((substring.charAt(0) - '0') * 1000) + ((substring.charAt(1) - '0') * 100) + ((substring.charAt(2) - '0') * 10) + (substring.charAt(3) - '0'), i, charAt2);
                            String sb3 = sb.toString();
                            k61.d(sb3, "toString(...)");
                            String absolutePath = file.getAbsolutePath();
                            k61.d(absolutePath, "getAbsolutePath(...)");
                            String sb4 = sb2.toString();
                            k61.d(sb4, "toString(...)");
                            arrayList.add(new yd1(sb3, absolutePath, sb4, gregorianCalendar));
                        }
                    }
                }
            }
        }
        final bw0 bw0Var = new bw0() { // from class: zd1
            @Override // defpackage.bw0
            public final Object invoke(Object obj, Object obj2) {
                int e;
                e = be1.e((yd1) obj, (yd1) obj2);
                return Integer.valueOf(e);
            }
        };
        j20.v(arrayList, new Comparator() { // from class: ae1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int f;
                f = be1.f(bw0.this, obj, obj2);
                return f;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(yd1 yd1Var, yd1 yd1Var2) {
        return yd1Var2.a().compareTo(yd1Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(bw0 bw0Var, Object obj, Object obj2) {
        return ((Number) bw0Var.invoke(obj, obj2)).intValue();
    }

    private final String g(int i) {
        if (i >= 0 && i < 12) {
            try {
                Calendar calendar = Calendar.getInstance();
                if (calendar == null) {
                    return "?";
                }
                calendar.set(5, 1);
                calendar.set(2, i);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("LLLL");
                simpleDateFormat.setCalendar(calendar);
                Date time = calendar.getTime();
                if (time == null) {
                    return "?";
                }
                String format = simpleDateFormat.format(time);
                return format == null ? "?" : format;
            } catch (IllegalArgumentException unused) {
            }
        }
        return "?";
    }

    public final List c() {
        return d(h());
    }

    public final String h() {
        String logPath = Journal.getLogPath();
        return logPath == null ? "" : logPath;
    }
}
