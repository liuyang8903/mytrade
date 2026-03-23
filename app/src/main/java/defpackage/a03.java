package defpackage;

import android.content.Context;
import android.widget.AdapterView;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a03 implements AdapterView.OnItemClickListener {
    private final ag0 m;
    private final Context n;
    private final e62 o;
    private final rv2 p;

    public a03(ag0 ag0Var, Context context, e62 e62Var, rv2 rv2Var) {
        v11.e(ag0Var, "drawerAdapter");
        v11.e(context, "context");
        v11.e(e62Var, "router");
        v11.e(rv2Var, "urlManager");
        this.m = ag0Var;
        this.n = context;
        this.o = e62Var;
        this.p = rv2Var;
    }

    private final void b(boolean z, int i) {
        if (z) {
            this.m.m(i);
            this.m.notifyDataSetChanged();
        } else {
            this.m.n(null);
            this.m.notifyDataSetChanged();
        }
    }

    public final void a(int i) {
        b(xc0.g(R.id.content, i), this.m.j(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onItemClick(android.widget.AdapterView r10, android.view.View r11, int r12, long r13) {
        /*
            r9 = this;
            java.lang.String r13 = "parent"
            defpackage.v11.e(r10, r13)
            java.lang.String r10 = "view"
            defpackage.v11.e(r11, r10)
            ag0 r10 = r9.m
            java.lang.Object r10 = r10.getItem(r12)
            java.lang.String r11 = "null cannot be cast to non-null type net.metaquotes.metatrader4.ui.drawer.DrawerAdapter.DrawerRecord"
            defpackage.v11.c(r10, r11)
            ag0$a r10 = (ag0.a) r10
            r11 = 1
            r13 = 2131362154(0x7f0a016a, float:1.834408E38)
            r14 = 0
            e62 r0 = r9.o     // Catch: java.lang.Throwable -> L31
            sk1 r0 = r0.a(r13)     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "getCurrentDestination(...)"
            defpackage.v11.d(r0, r1)     // Catch: java.lang.Throwable -> L31
            int r1 = r10.c     // Catch: java.lang.Throwable -> L31
            int r0 = r0.s()     // Catch: java.lang.Throwable -> L31
            if (r1 != r0) goto L32
            r0 = 1
            goto L33
        L31:
        L32:
            r0 = 0
        L33:
            int r10 = r10.c
            r1 = 2131362242(0x7f0a01c2, float:1.834426E38)
            if (r10 != r1) goto L40
            android.content.Context r10 = r9.n
            defpackage.ar2.h(r10)
            return
        L40:
            r1 = 2131362243(0x7f0a01c3, float:1.8344261E38)
            r2 = 0
            if (r10 != r1) goto L56
            e62 r10 = r9.o
            r11 = 2131362683(0x7f0a037b, float:1.8345154E38)
            r10.d(r13, r11, r2)
            rv2 r10 = r9.p
            android.content.Context r11 = r9.n
            r10.e(r11)
            return
        L56:
            r1 = 2131362241(0x7f0a01c1, float:1.8344257E38)
            if (r10 != r1) goto L63
            rv2 r10 = r9.p
            android.content.Context r11 = r9.n
            r10.d(r11)
            return
        L63:
            if (r0 == 0) goto L6e
            r13 = 12000(0x2ee0, float:1.6816E-41)
            net.metaquotes.metatrader4.terminal.Publisher.publish(r13, r10, r14)
            r9.b(r11, r12)
            return
        L6e:
            r9.b(r11, r12)
            jl1$a r3 = new jl1$a
            r3.<init>()
            r7 = 4
            r8 = 0
            r4 = 0
            r5 = 1
            r6 = 0
            jl1$a r10 = jl1.a.l(r3, r4, r5, r6, r7, r8)
            jl1 r10 = r10.a()
            e62 r11 = r9.o
            ag0 r12 = r9.m
            int r12 = r12.g()
            r11.b(r13, r12, r2, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a03.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }
}
