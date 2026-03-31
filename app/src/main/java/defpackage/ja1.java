package defpackage;

import android.text.TextUtils;
import androidx.lifecycle.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ja1 extends lb3 {
    private final ne2 b;
    private final s63 c;
    private final ho1 d = new ho1(new ArrayList());
    private final ho1 e = new ho1();

    public ja1(ne2 ne2Var, s63 s63Var) {
        this.b = ne2Var;
        this.c = s63Var;
    }

    public void g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new y91(this.b.getString(hb2.R1), null));
        for (Locale locale : this.c.b()) {
            arrayList.add(new y91(this.c.getDisplayName(locale), locale));
        }
        this.d.q(arrayList);
    }

    public y91 h(String str, List list) {
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                return null;
            }
            Locale a = ((y91) list.get(i)).a();
            if (TextUtils.equals(str, a != null ? a.toString() : null)) {
                return (y91) list.get(i);
            }
            i++;
        }
    }

    public q i() {
        return this.d;
    }

    public q j() {
        return this.e;
    }

    public void k(y91 y91Var) {
        this.e.q(y91Var);
    }
}
