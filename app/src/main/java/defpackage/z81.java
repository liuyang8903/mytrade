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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class z81 {
    private final List d(String str) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = new File(str).listFiles();
        if (listFiles == null) {
            return arrayList;
        }
        for (File file : listFiles) {
            String name = file.getName();
            v11.d(name, "getName(...)");
            if (yi2.q(name, ".log", false, 2, null)) {
                String name2 = file.getName();
                v11.d(name2, "getName(...)");
                String substring = name2.substring(0, file.getName().length() - 4);
                v11.d(substring, "substring(...)");
                if (new u32("\\d{8}").f(substring)) {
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
                            v11.d(substring2, "substring(...)");
                            sb.append(substring2);
                            sb2.append(charAt2);
                            sb2.append('.');
                            sb2.append(charAt);
                            sb2.append('.');
                            String substring3 = substring.substring(0, substring.length() - 4);
                            v11.d(substring3, "substring(...)");
                            sb2.append(substring3);
                            GregorianCalendar gregorianCalendar = new GregorianCalendar(((substring.charAt(0) - '0') * 1000) + ((substring.charAt(1) - '0') * 100) + ((substring.charAt(2) - '0') * 10) + (substring.charAt(3) - '0'), i, charAt2);
                            String sb3 = sb.toString();
                            v11.d(sb3, "toString(...)");
                            String absolutePath = file.getAbsolutePath();
                            v11.d(absolutePath, "getAbsolutePath(...)");
                            String sb4 = sb2.toString();
                            v11.d(sb4, "toString(...)");
                            arrayList.add(new w81(sb3, absolutePath, sb4, gregorianCalendar));
                        }
                    }
                }
            }
        }
        final zr0 zr0Var = new zr0() { // from class: x81
            @Override // defpackage.zr0
            public final Object r(Object obj, Object obj2) {
                int e;
                e = z81.e((w81) obj, (w81) obj2);
                return Integer.valueOf(e);
            }
        };
        j10.s(arrayList, new Comparator() { // from class: y81
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int f;
                f = z81.f(zr0.this, obj, obj2);
                return f;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(w81 w81Var, w81 w81Var2) {
        return w81Var2.a().compareTo(w81Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(zr0 zr0Var, Object obj, Object obj2) {
        return ((Number) zr0Var.r(obj, obj2)).intValue();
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
