package defpackage;

import java.util.ArrayList;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class tl0 {
    private static final ArrayList a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(0);
        arrayList.add(2);
        arrayList.add(1);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
    }

    public static void a(int i) {
        Object f = Settings.f("Chart.Objects.Favorite");
        if (f == null) {
            f = a.clone();
        }
        try {
            ArrayList arrayList = (ArrayList) f;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                if (((Integer) arrayList.get(i2)).intValue() == i) {
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            if (arrayList.size() < 6) {
                arrayList.add(Integer.valueOf(i));
            }
            for (int size = arrayList.size() - 1; size > 0; size--) {
                arrayList.set(size, (Integer) arrayList.get(size - 1));
            }
            arrayList.set(0, Integer.valueOf(i));
            while (arrayList.size() > 6) {
                arrayList.remove(arrayList.size() - 1);
            }
            Settings.q("Chart.Objects.Favorite", arrayList);
        } catch (ClassCastException unused) {
            Settings.q("Chart.Objects.Favorite", null);
        }
    }

    public static ArrayList b() {
        Object f = Settings.f("Chart.Objects.Favorite");
        if (f == null) {
            f = a.clone();
        }
        try {
            return (ArrayList) f;
        } catch (ClassCastException unused) {
            return null;
        }
    }
}
