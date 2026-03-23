package defpackage;

import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class fm1 {
    private final String a;
    private im1 b;
    private boolean c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String value();
    }

    public fm1() {
        this.a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ui1 h(fm1 fm1Var, jl1 jl1Var, a aVar, ui1 ui1Var) {
        sk1 f;
        v11.e(ui1Var, "backStackEntry");
        sk1 e = ui1Var.e();
        if (!cq1.a(e)) {
            e = null;
        }
        if (e == null || (f = fm1Var.f(e, ui1Var.c(), jl1Var, aVar)) == null) {
            return null;
        }
        return v11.a(f, e) ? ui1Var : fm1Var.d().b(f, f.i(ui1Var.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 k(kl1 kl1Var) {
        v11.e(kl1Var, "$this$navOptions");
        kl1Var.d(true);
        return qu2.a;
    }

    public abstract sk1 c();

    protected final im1 d() {
        im1 im1Var = this.b;
        if (im1Var != null) {
            return im1Var;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public final boolean e() {
        return this.c;
    }

    public sk1 f(sk1 sk1Var, Bundle bundle, jl1 jl1Var, a aVar) {
        v11.e(sk1Var, "destination");
        return sk1Var;
    }

    public void g(List list, final jl1 jl1Var, final a aVar) {
        v11.e(list, "entries");
        Iterator it = wb2.j(wb2.o(j10.L(list), new lr0(jl1Var, aVar) { // from class: dm1
            public final /* synthetic */ jl1 n;

            @Override // defpackage.lr0
            public final Object g(Object obj) {
                ui1 h;
                h = fm1.h(fm1.this, this.n, null, (ui1) obj);
                return h;
            }
        })).iterator();
        while (it.hasNext()) {
            d().l((ui1) it.next());
        }
    }

    public void i(im1 im1Var) {
        v11.e(im1Var, "state");
        this.b = im1Var;
        this.c = true;
    }

    public void j(ui1 ui1Var) {
        v11.e(ui1Var, "backStackEntry");
        sk1 e = ui1Var.e();
        if (!cq1.a(e)) {
            e = null;
        }
        if (e == null) {
            return;
        }
        f(e, null, ll1.a(new lr0() { // from class: em1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 k;
                k = fm1.k((kl1) obj);
                return k;
            }
        }), null);
        d().g(ui1Var);
    }

    public void l(Bundle bundle) {
        v11.e(bundle, "savedState");
    }

    public Bundle m() {
        return null;
    }

    public void n(ui1 ui1Var, boolean z) {
        v11.e(ui1Var, "popUpTo");
        List list = (List) d().c().getValue();
        if (!list.contains(ui1Var)) {
            throw new IllegalStateException(("popBackStack was called with " + ui1Var + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        ui1 ui1Var2 = null;
        while (o()) {
            ui1Var2 = (ui1) listIterator.previous();
            if (v11.a(ui1Var2, ui1Var)) {
                break;
            }
        }
        if (ui1Var2 != null) {
            d().i(ui1Var2, z);
        }
    }

    public boolean o() {
        return true;
    }

    public fm1(String str) {
        v11.e(str, "name");
        this.a = str;
    }
}
