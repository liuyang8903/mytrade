package defpackage;

import android.content.Context;
import android.widget.AdapterView;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vd3 implements AdapterView.OnItemClickListener {
    private final ei0 m;
    private final Context n;
    private final jg2 o;
    private final h93 p;

    public vd3(ei0 ei0Var, Context context, jg2 jg2Var, h93 h93Var) {
        k61.e(ei0Var, "drawerAdapter");
        k61.e(context, "context");
        k61.e(jg2Var, "router");
        k61.e(h93Var, "urlManager");
        this.m = ei0Var;
        this.n = context;
        this.o = jg2Var;
        this.p = h93Var;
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
        b(xe0.i(R.id.content, i), this.m.j(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onItemClick(android.widget.AdapterView r10, android.view.View r11, int r12, long r13) {
        /*
            r9 = this;
            java.lang.String r13 = "parent"
            defpackage.k61.e(r10, r13)
            java.lang.String r10 = "view"
            defpackage.k61.e(r11, r10)
            ei0 r10 = r9.m
            java.lang.Object r10 = r10.getItem(r12)
            java.lang.String r11 = "null cannot be cast to non-null type net.metaquotes.metatrader4.ui.drawer.DrawerAdapter.DrawerRecord"
            defpackage.k61.c(r10, r11)
            ei0$a r10 = (ei0.a) r10
            r11 = 1
            r13 = 2131362173(0x7f0a017d, float:1.834412E38)
            r14 = 0
            jg2 r0 = r9.o     // Catch: java.lang.Throwable -> L31
            ar1 r0 = r0.a(r13)     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "getCurrentDestination(...)"
            defpackage.k61.d(r0, r1)     // Catch: java.lang.Throwable -> L31
            int r1 = r10.c     // Catch: java.lang.Throwable -> L31
            int r0 = r0.r()     // Catch: java.lang.Throwable -> L31
            if (r1 != r0) goto L31
            r0 = r11
            goto L32
        L31:
            r0 = r14
        L32:
            int r10 = r10.c
            r1 = 2131362265(0x7f0a01d9, float:1.8344306E38)
            if (r10 != r1) goto L3f
            android.content.Context r10 = r9.n
            defpackage.m33.h(r10)
            return
        L3f:
            r1 = 2131362266(0x7f0a01da, float:1.8344308E38)
            r2 = 0
            if (r10 != r1) goto L55
            jg2 r10 = r9.o
            r11 = 2131362713(0x7f0a0399, float:1.8345214E38)
            r10.d(r13, r11, r2)
            h93 r10 = r9.p
            android.content.Context r11 = r9.n
            r10.e(r11)
            return
        L55:
            r1 = 2131362264(0x7f0a01d8, float:1.8344304E38)
            if (r10 != r1) goto L62
            h93 r10 = r9.p
            android.content.Context r11 = r9.n
            r10.d(r11)
            return
        L62:
            if (r0 == 0) goto L6d
            r13 = 12000(0x2ee0, float:1.6816E-41)
            net.metaquotes.metatrader4.terminal.Publisher.publish(r13, r10, r14)
            r9.b(r11, r12)
            return
        L6d:
            r9.b(r11, r12)
            rr1$a r3 = new rr1$a
            r3.<init>()
            r7 = 4
            r8 = 0
            r4 = 0
            r5 = 1
            r6 = 0
            rr1$a r10 = rr1.a.l(r3, r4, r5, r6, r7, r8)
            rr1 r10 = r10.a()
            jg2 r11 = r9.o
            ei0 r12 = r9.m
            int r12 = r12.g()
            r11.b(r13, r12, r2, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd3.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }
}
