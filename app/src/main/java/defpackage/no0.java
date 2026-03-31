package defpackage;

import java.util.ArrayList;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class no0 {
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
