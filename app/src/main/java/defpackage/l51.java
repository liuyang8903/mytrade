package defpackage;

import android.text.TextUtils;
import androidx.lifecycle.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class l51 extends tx2 {
    private final t42 n;
    private final kt2 o;
    private final gi1 p = new gi1(new ArrayList());
    private final gi1 q = new gi1();

    public l51(t42 t42Var, kt2 kt2Var) {
        this.n = t42Var;
        this.o = kt2Var;
    }

    public void m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a51(this.n.getString(x12.R1), null));
        for (Locale locale : this.o.b()) {
            arrayList.add(new a51(this.o.getDisplayName(locale), locale));
        }
        this.p.q(arrayList);
    }

    public a51 o(String str, List list) {
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                return null;
            }
            Locale a = ((a51) list.get(i)).a();
            if (TextUtils.equals(str, a != null ? a.toString() : null)) {
                return (a51) list.get(i);
            }
            i++;
        }
    }

    public q p() {
        return this.p;
    }

    public q q() {
        return this.q;
    }

    public void r(a51 a51Var) {
        this.q.q(a51Var);
    }
}
