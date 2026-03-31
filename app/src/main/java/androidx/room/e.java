package androidx.room;

import androidx.room.c;
import defpackage.dy1;
import defpackage.k61;
import defpackage.uo2;
import defpackage.vu2;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e {
    private final c.b a;
    private final int[] b;
    private final String[] c;
    private final Set d;

    public e(c.b bVar, int[] iArr, String[] strArr) {
        k61.e(bVar, "observer");
        k61.e(iArr, "tableIds");
        k61.e(strArr, "tableNames");
        this.a = bVar;
        this.b = iArr;
        this.c = strArr;
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.d = !(strArr.length == 0) ? uo2.c(strArr[0]) : uo2.d();
    }

    public final c.b a() {
        return this.a;
    }

    public final int[] b() {
        return this.b;
    }

    public final void c(Set set) {
        Set d;
        k61.e(set, "invalidatedTablesIds");
        int[] iArr = this.b;
        int length = iArr.length;
        if (length != 0) {
            int i = 0;
            if (length != 1) {
                Set b = uo2.b();
                int[] iArr2 = this.b;
                int length2 = iArr2.length;
                int i2 = 0;
                while (i < length2) {
                    int i3 = i2 + 1;
                    if (set.contains(Integer.valueOf(iArr2[i]))) {
                        b.add(this.c[i2]);
                    }
                    i++;
                    i2 = i3;
                }
                d = uo2.a(b);
            } else {
                d = set.contains(Integer.valueOf(iArr[0])) ? this.d : uo2.d();
            }
        } else {
            d = uo2.d();
        }
        if (d.isEmpty()) {
            return;
        }
        this.a.c(d);
    }

    public final void d(Set set) {
        Set d;
        k61.e(set, "invalidatedTablesNames");
        int length = this.c.length;
        if (length == 0) {
            d = uo2.d();
        } else if (length != 1) {
            Set b = uo2.b();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String[] strArr = this.c;
                int length2 = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length2) {
                        String str2 = strArr[i];
                        if (vu2.x(str2, str, true)) {
                            b.add(str2);
                            break;
                        }
                        i++;
                    }
                }
            }
            d = uo2.a(b);
        } else {
            if (!dy1.a(set) || !set.isEmpty()) {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    if (vu2.x((String) it2.next(), this.c[0], true)) {
                        d = this.d;
                        break;
                    }
                }
            }
            d = uo2.d();
        }
        if (d.isEmpty()) {
            return;
        }
        this.a.c(d);
    }
}
