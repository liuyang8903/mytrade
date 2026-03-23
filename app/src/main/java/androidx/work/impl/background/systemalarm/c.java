package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.e;
import defpackage.a43;
import defpackage.e91;
import defpackage.g43;
import defpackage.l23;
import defpackage.s00;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class c {
    private static final String f = e91.i("ConstraintsCmdHandler");
    private final Context a;
    private final s00 b;
    private final int c;
    private final e d;
    private final l23 e;

    c(Context context, s00 s00Var, int i, e eVar) {
        this.a = context;
        this.b = s00Var;
        this.c = i;
        this.d = eVar;
        this.e = new l23(eVar.g().q());
    }

    void a() {
        List<a43> j = this.d.g().r().K().j();
        ConstraintProxy.a(this.a, j);
        ArrayList arrayList = new ArrayList(j.size());
        long a = this.b.a();
        for (a43 a43Var : j) {
            if (a >= a43Var.c() && (!a43Var.l() || this.e.a(a43Var))) {
                arrayList.add(a43Var);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a43 a43Var2 = (a43) obj;
            String str = a43Var2.a;
            Intent c = b.c(this.a, g43.a(a43Var2));
            e91.e().a(f, "Creating a delay_met command for workSpec with id (" + str + ")");
            this.d.f().b().execute(new e.b(this.d, c, this.c));
        }
    }
}
