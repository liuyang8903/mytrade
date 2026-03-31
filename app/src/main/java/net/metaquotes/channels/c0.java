package net.metaquotes.channels;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ar1;
import defpackage.bb1;
import defpackage.cn1;
import defpackage.dy;
import defpackage.e7;
import defpackage.ea2;
import defpackage.f7;
import defpackage.ff;
import defpackage.hb2;
import defpackage.jf1;
import defpackage.l11;
import defpackage.l4;
import defpackage.le2;
import defpackage.lf0;
import defpackage.ma2;
import defpackage.mm;
import defpackage.ow2;
import defpackage.p11;
import defpackage.qy1;
import defpackage.rr1;
import defpackage.ss1;
import defpackage.st1;
import defpackage.td3;
import defpackage.tn1;
import defpackage.v20;
import defpackage.w11;
import defpackage.wb;
import defpackage.x11;
import defpackage.x82;
import defpackage.y72;
import defpackage.zh1;
import defpackage.zx1;
import java.util.List;
import net.metaquotes.channels.c0;
import net.metaquotes.channels.w;
import net.metaquotes.channels.y;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class c0 extends n1 {
    protected int L0;
    e2 M0;
    NotificationsBase N0;
    ss1 O0;
    st1 P0;
    l4 Q0;
    jf1 R0;
    y72 S0;
    mm T0;
    tn1 U0;
    l11 V0;
    x82 W0;
    wb X0;
    td3 Y0;
    protected y Z0;
    protected ff a1;
    protected RecyclerView b1;
    protected z c1;
    private View d1;
    private View e1;
    private final qy1 f1;
    private final x11 g1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        a() {
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(w wVar) {
            c0.this.A3(wVar);
        }

        @Override // defpackage.qy1
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar) {
            c0.this.O3(wVar);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements x11 {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(w wVar) {
            c0.this.Z0.J(wVar);
        }

        @Override // defpackage.x11
        public /* synthetic */ void c(Object obj) {
            w11.a(this, obj);
        }

        @Override // defpackage.x11
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(w wVar) {
            c0.this.O3(wVar);
        }

        @Override // defpackage.x11
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void a(final w wVar) {
            View s0 = c0.this.s0();
            if (s0 != null) {
                s0.postDelayed(new Runnable() { // from class: net.metaquotes.channels.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0.b.this.f(wVar);
                    }
                }, 250L);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements f7.a {
        c() {
        }

        @Override // f7.a
        public void a() {
            c0.this.Z0.H(false);
        }

        @Override // f7.a
        public /* synthetic */ void b() {
            e7.a(this);
        }
    }

    public c0(int i) {
        super(i);
        this.L0 = -1;
        this.f1 = new a();
        this.g1 = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C3(le2 le2Var) {
        P2(this.d1, le2Var.f() == le2.a.LOADING);
        if (le2Var.f() == le2.a.SUCCESS) {
            P2(this.e1, ((List) le2Var.d()).isEmpty());
            this.c1.S((List) le2Var.d());
        } else if (le2Var.f() == le2.a.ERROR) {
            v2(this.e1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D3(y.c cVar) {
        if (cVar instanceof y.c.a) {
            z3();
        }
        if (cVar instanceof y.c.C0120c) {
            L3(R1());
        }
        if (cVar instanceof y.c.b) {
            E3(((y.c.b) cVar).a());
        }
    }

    private void E3(String str) {
        this.Y0.a(R1(), str);
    }

    private void L3(Context context) {
        zh1 zh1Var = new zh1(context);
        zh1Var.G(context.getString(hb2.l1));
        zh1Var.M(hb2.j1, new DialogInterface.OnClickListener() { // from class: ps
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.s3(dialogInterface, i);
            }
        });
        zh1Var.I(hb2.d, new DialogInterface.OnClickListener() { // from class: qs
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        zh1Var.w();
    }

    private void M3(String str, final String str2) {
        S3(p0(hb2.v, str), o0(hb2.M0), new p11() { // from class: os
            @Override // defpackage.p11
            public final void a() {
                c0.this.u3(str2);
            }
        });
    }

    private void N3(final ChatDialog chatDialog) {
        String p0;
        if (chatDialog.isPreSubscribe()) {
            return;
        }
        boolean z = chatDialog.totalUsers > 1;
        String o0 = o0((!z || chatDialog.isPrivate()) ? hb2.M0 : hb2.S1);
        if (chatDialog.isGroup()) {
            p0 = p0(z ? hb2.w0 : hb2.y, lf0.a(chatDialog));
        } else if (chatDialog.isChannel()) {
            p0 = p0(z ? hb2.w0 : hb2.w, lf0.a(chatDialog));
        } else {
            p0 = p0(hb2.v, lf0.a(chatDialog));
        }
        S3(p0, o0, new p11() { // from class: rs
            @Override // defpackage.p11
            public final void a() {
                c0.this.t3(chatDialog);
            }
        });
    }

    private void R3(Context context) {
        this.Q0.a("MQL5 Profile Delete Click");
        zh1 zh1Var = new zh1(context);
        zh1Var.G(context.getString(hb2.k1));
        zh1Var.M(hb2.M0, new DialogInterface.OnClickListener() { // from class: ss
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.y3(dialogInterface, i);
            }
        });
        zh1Var.I(hb2.d, new DialogInterface.OnClickListener() { // from class: ts
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        zh1Var.w();
    }

    public static /* synthetic */ void T2(p11 p11Var, DialogInterface dialogInterface, int i) {
        if (p11Var != null) {
            p11Var.a();
        }
    }

    private void h3(Menu menu) {
        MenuItem add = menu.add(0, ma2.k2, 0, R1().getString(hb2.h1));
        add.setIcon(new v20(R1()).c(ea2.g));
        add.setEnabled(this.P0.a());
        add.setShowAsAction(6);
        View actionView = add.getActionView();
        if (actionView != null) {
            actionView.setContentDescription(i0().getString(hb2.F0));
        }
    }

    private rr1 l3(int i) {
        ar1 a2 = this.O0.a(i);
        if (a2 == null) {
            return null;
        }
        int r = a2.r();
        if (r == ma2.H2 || r == ma2.N2) {
            return new rr1.a().g(r, true).a();
        }
        return null;
    }

    private void m3(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("NAV_PUSH_MESSAGES");
        if (bundle2 != null) {
            bundle.remove("NAV_PUSH_MESSAGES");
            int i = this.y0.a() ? ma2.w0 : ma2.s0;
            this.O0.b(i, ma2.N2, bundle2, l3(i));
            return;
        }
        Bundle bundle3 = bundle.getBundle("NAV_CHAT_MESSAGES");
        if (bundle3 != null) {
            bundle.remove("NAV_CHAT_MESSAGES");
            int i2 = this.y0.a() ? ma2.w0 : ma2.s0;
            this.O0.b(i2, ma2.H2, bundle3, l3(i2));
            return;
        }
        Bundle bundle4 = bundle.getBundle("NAV_ACTION_SEND");
        if (bundle4 != null) {
            bundle.remove("NAV_ACTION_SEND");
            int i3 = ma2.s0;
            this.O0.b(i3, ma2.J2, bundle4, l3(i3));
        } else {
            Bundle bundle5 = bundle.getBundle("NAV_LOGIN_SCREEN");
            if (bundle5 != null) {
                bundle.remove("NAV_LOGIN_SCREEN");
                this.U0.b(bundle5.getBoolean("registration"));
            }
        }
    }

    private void n3() {
        this.W0.q(H());
    }

    private void o3() {
        this.V0.a(new c());
    }

    private void q3() {
        y yVar = (y) new androidx.lifecycle.f0(this).b(y.class);
        this.Z0 = yVar;
        yVar.t().j(t0(), new zx1() { // from class: ws
            @Override // defpackage.zx1
            public final void d(Object obj) {
                c0.this.C3((le2) obj);
            }
        });
        this.Z0.u().j(t0(), new zx1() { // from class: xs
            @Override // defpackage.zx1
            public final void d(Object obj) {
                c0.this.D3((y.c) obj);
            }
        });
        this.Z0.O(this.L0).H(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r3(DialogInterface dialogInterface, int i) {
        this.T0.b(i);
        this.M0.X0();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s3(DialogInterface dialogInterface, int i) {
        this.Z0.L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3(ChatDialog chatDialog) {
        if (this.M0.F(chatDialog)) {
            this.Q0.b(new bb1().a(chatDialog.type));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(String str) {
        this.N0.deleteAllInGroup(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.a1.N(false);
        this.Z0.I();
        this.Q0.a("MQL5 Logout");
        if (this.y0.a()) {
            this.O0.d(ma2.w0, ma2.K2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3() {
        this.Z0.I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3() {
        R3(R1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(DialogInterface dialogInterface, int i) {
        this.Z0.M();
    }

    private void z3() {
        this.Q0.a("Account Delete Failed");
        zh1 zh1Var = new zh1(R1());
        zh1Var.R(hb2.L);
        zh1Var.I(hb2.A1, null);
        zh1Var.a().show();
    }

    public void A3(w wVar) {
        B3(wVar, null);
    }

    public void B3(w wVar, Long l) {
        ChatDialog chatDialog;
        Integer num;
        Bundle bundle = new Bundle();
        if (wVar instanceof w.a) {
            chatDialog = ((w.a) wVar).d();
            num = Integer.valueOf(ma2.H2);
            bundle.putLong("chat_id", chatDialog.id);
            if (l != null) {
                bundle.putLong("scroll_to_message_id", l.longValue());
            }
        } else if (wVar instanceof w.b) {
            num = Integer.valueOf(ma2.N2);
            bundle.putString("PUSH_GROUP", ((w.b) wVar).d());
            chatDialog = null;
        } else {
            chatDialog = null;
            num = null;
        }
        this.Z0.N(chatDialog);
        if (num != null) {
            int i = this.y0.a() ? ma2.w0 : ma2.s0;
            ar1 a2 = this.O0.a(i);
            this.O0.b(i, num.intValue(), bundle, a2 != null ? new rr1.a().g(a2.r(), false).a() : null);
        }
    }

    protected void F3() {
        this.O0.d(this.y0.a() ? ma2.w0 : ma2.s0, ma2.B2, null);
    }

    protected void G3() {
        if (this.y0.a()) {
            this.O0.d(ma2.w0, ma2.K2, null);
        }
    }

    protected void H3(boolean z, boolean z2) {
        if (z2) {
            this.Q0.a(z ? "Chats Register Click" : "Chats Signin Click");
        }
        this.U0.b(z);
    }

    protected void I3() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + Q1().getPackageName()));
        try {
            Q1().startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            intent.setData(Uri.parse("https://www.metatrader5.com/ru/mobile-trading/android"));
            try {
                Q1().startActivity(intent);
            } catch (ActivityNotFoundException unused2) {
            }
        }
    }

    protected void J3() {
        ((cn1) this.S0.get()).h("https://www.mql5.com/" + this.R0.a(Q1().getResources().getConfiguration().locale) + "/users/" + this.M0.C()).g("chat").e("profile").f(Q1());
    }

    protected void K3() {
        int a2 = this.T0.a();
        zh1 zh1Var = new zh1(R1());
        zh1Var.Q(new String[]{"auto", "msg1.mql5.com:443", "msg2.mql5.com:443", "msg3.mql5.com:443", "msg4.mql5.com:443"}, a2, new DialogInterface.OnClickListener() { // from class: ct
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.r3(dialogInterface, i);
            }
        });
        zh1Var.w();
    }

    public void O3(w wVar) {
        if (wVar instanceof w.a) {
            N3(((w.a) wVar).d());
        }
        if (wVar instanceof w.b) {
            w.b bVar = (w.b) wVar;
            M3(bVar.f(), bVar.d());
        }
    }

    protected void P3() {
        zh1 zh1Var = new zh1(Q1());
        zh1Var.G(p0(hb2.M, this.M0.C()));
        zh1Var.M(hb2.e1, new DialogInterface.OnClickListener() { // from class: ys
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.v3(dialogInterface, i);
            }
        });
        zh1Var.I(hb2.d, new DialogInterface.OnClickListener() { // from class: zs
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        zh1Var.w();
    }

    protected void Q3() {
        dy p3 = new dy().o3(new p11() { // from class: net.metaquotes.channels.a0
            @Override // defpackage.p11
            public final void a() {
                c0.this.J3();
            }
        }).m3(new p11() { // from class: net.metaquotes.channels.b0
            @Override // defpackage.p11
            public final void a() {
                c0.this.F3();
            }
        }).n3(new p11() { // from class: at
            @Override // defpackage.p11
            public final void a() {
                c0.this.w3();
            }
        }).p3(new p11() { // from class: bt
            @Override // defpackage.p11
            public final void a() {
                c0.this.x3();
            }
        });
        p3.A2(M(), p3.q0());
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(k3(), viewGroup, false);
    }

    protected void S3(String str, String str2, final p11 p11Var) {
        zh1 zh1Var = new zh1(Q1());
        zh1Var.G(str);
        zh1Var.N(str2, new DialogInterface.OnClickListener() { // from class: us
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.T2(p11.this, dialogInterface, i);
            }
        });
        zh1Var.I(hb2.d, new DialogInterface.OnClickListener() { // from class: vs
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        zh1Var.w();
    }

    protected void T3(Object obj) {
        String str = obj instanceof ChatDialog ? ((ChatDialog) obj).name : "??";
        zh1 zh1Var = new zh1(Q1());
        zh1Var.G(p0(hb2.E, str));
        zh1Var.M(hb2.A1, new DialogInterface.OnClickListener() { // from class: ns
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        zh1Var.w();
    }

    protected void U3(long j, z.b bVar) {
        int d0 = this.c1.d0(j);
        if (d0 != -1) {
            this.c1.p(d0, bVar);
        }
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void V0() {
        l11 l11Var = this.V0;
        if (l11Var != null) {
            l11Var.b();
        }
        super.V0();
    }

    protected void V3(PushDialogItem pushDialogItem, z.b bVar) {
        int g0 = this.c1.g0(new x().c(pushDialogItem));
        if (g0 != -1) {
            this.c1.p(g0, bVar);
        }
    }

    protected void W3(long j, z.b bVar) {
        int e0 = this.c1.e0(j);
        if (e0 != -1) {
            this.c1.p(e0, bVar);
        }
    }

    public void i3(Menu menu) {
        MenuItem add = menu.add(0, ma2.o2, 0, hb2.W0);
        add.setIcon(new v20(R1()).c(ea2.L));
        add.setShowAsAction(6);
        View actionView = add.getActionView();
        if (actionView != null) {
            actionView.setContentDescription(i0().getString(hb2.I0));
        }
    }

    public void j3(Menu menu) {
        MenuItem add = menu.add(0, ma2.m2, 0, hb2.L0);
        add.setIcon(new v20(R1()).c(ea2.y));
        add.setShowAsAction(2);
        i3(menu);
        if (this.Z0.y()) {
            h3(menu);
            menu.add(0, ma2.p2, 0, hb2.D1);
        }
        if (!this.X0.b().isEmpty()) {
            menu.add(0, ma2.j2, 0, hb2.o);
        }
        if (this.Z0.y() || this.Z0.z()) {
            menu.add(0, ma2.n2, 0, hb2.e1);
        }
        if (this.M0.J(131729415060816386L) != null) {
            menu.add(0, ma2.h2, 0, "Access point");
        }
    }

    protected abstract int k3();

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        this.Z0.P();
        m3(L());
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        this.Z0.Q();
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        p3();
        z zVar = new z(this.M0, this.N0);
        this.c1 = zVar;
        zVar.p0(this.f1);
        this.c1.q0(new ow2(false, true, true), this.g1);
        this.d1 = view.findViewById(ma2.W1);
        this.e1 = view.findViewById(ma2.Z0);
        RecyclerView recyclerView = (RecyclerView) t2(ma2.j3);
        this.b1 = recyclerView;
        recyclerView.setAdapter(this.c1);
        this.b1.setItemAnimator(null);
        q3();
        o3();
        n3();
    }

    protected void p3() {
        Bundle L = L();
        if (L != null) {
            this.L0 = L.getInt("ChatDialogsType", -1);
        }
    }
}
