package net.metaquotes.channels;

import android.app.AlertDialog;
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
import defpackage.bh1;
import defpackage.c12;
import defpackage.c22;
import defpackage.c61;
import defpackage.dx0;
import defpackage.gm1;
import defpackage.gn1;
import defpackage.h7;
import defpackage.ha1;
import defpackage.i7;
import defpackage.j02;
import defpackage.jd0;
import defpackage.jl1;
import defpackage.kx;
import defpackage.kx0;
import defpackage.lx0;
import defpackage.nk2;
import defpackage.ny1;
import defpackage.nz1;
import defpackage.pq1;
import defpackage.r4;
import defpackage.r42;
import defpackage.sb;
import defpackage.sh1;
import defpackage.sk1;
import defpackage.u02;
import defpackage.ul;
import defpackage.ux0;
import defpackage.v10;
import defpackage.x12;
import defpackage.xe;
import defpackage.yp1;
import defpackage.yw0;
import defpackage.yz2;
import java.util.List;
import net.metaquotes.channels.c0;
import net.metaquotes.channels.w;
import net.metaquotes.channels.y;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c0 extends m1 {
    protected int L0;
    d2 M0;
    NotificationsBase N0;
    gm1 O0;
    gn1 P0;
    r4 Q0;
    ha1 R0;
    ny1 S0;
    ul T0;
    sh1 U0;
    yw0 V0;
    nz1 W0;
    sb X0;
    yz2 Y0;
    protected y Z0;
    protected xe a1;
    protected RecyclerView b1;
    protected z c1;
    private View d1;
    private View e1;
    private final pq1 f1;
    private final lx0 g1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements pq1 {
        a() {
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(w wVar) {
            c0.this.y3(wVar);
        }

        @Override // defpackage.pq1
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar) {
            c0.this.M3(wVar);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements lx0 {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(w wVar) {
            c0.this.Z0.Q(wVar);
        }

        @Override // defpackage.lx0
        public /* synthetic */ void c(Object obj) {
            kx0.a(this, obj);
        }

        @Override // defpackage.lx0
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(w wVar) {
            c0.this.M3(wVar);
        }

        @Override // defpackage.lx0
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements i7.a {
        c() {
        }

        @Override // i7.a
        public void a() {
            c0.this.Z0.O(false);
        }

        @Override // i7.a
        public /* synthetic */ void b() {
            h7.a(this);
        }
    }

    public c0(int i) {
        super(i);
        this.L0 = -1;
        this.f1 = new a();
        this.g1 = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A3(r42 r42Var) {
        N2(this.d1, r42Var.f() == r42.a.LOADING);
        if (r42Var.f() == r42.a.SUCCESS) {
            N2(this.e1, ((List) r42Var.d()).isEmpty());
            this.c1.S((List) r42Var.d());
        } else if (r42Var.f() == r42.a.ERROR) {
            u2(this.e1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B3(y.c cVar) {
        if (cVar instanceof y.c.a) {
            x3();
        }
        if (cVar instanceof y.c.C0130c) {
            J3(R1());
        }
        if (cVar instanceof y.c.b) {
            C3(((y.c.b) cVar).a());
        }
    }

    private void C3(String str) {
        this.Y0.a(R1(), str);
    }

    private void J3(Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(context.getString(x12.l1));
        builder.setPositiveButton(x12.j1, new DialogInterface.OnClickListener() { // from class: xr
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.q3(dialogInterface, i);
            }
        });
        builder.setNegativeButton(x12.d, new DialogInterface.OnClickListener() { // from class: yr
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        builder.show();
    }

    private void K3(String str, final String str2) {
        Q3(p0(x12.v, str), o0(x12.M0), new dx0() { // from class: wr
            @Override // defpackage.dx0
            public final void a() {
                c0.this.s3(str2);
            }
        });
    }

    private void L3(final ChatDialog chatDialog) {
        String p0;
        if (chatDialog.isPreSubscribe()) {
            return;
        }
        boolean z = chatDialog.totalUsers > 1;
        String o0 = o0((!z || chatDialog.isPrivate()) ? x12.M0 : x12.S1);
        if (chatDialog.isGroup()) {
            p0 = p0(z ? x12.w0 : x12.y, jd0.a(chatDialog));
        } else if (chatDialog.isChannel()) {
            p0 = p0(z ? x12.w0 : x12.w, jd0.a(chatDialog));
        } else {
            p0 = p0(x12.v, jd0.a(chatDialog));
        }
        Q3(p0, o0, new dx0() { // from class: zr
            @Override // defpackage.dx0
            public final void a() {
                c0.this.r3(chatDialog);
            }
        });
    }

    private void P3(Context context) {
        this.Q0.a("MQL5 Profile Delete Click");
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(context.getString(x12.k1));
        builder.setPositiveButton(x12.M0, new DialogInterface.OnClickListener() { // from class: as
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.w3(dialogInterface, i);
            }
        });
        builder.setNegativeButton(x12.d, new DialogInterface.OnClickListener() { // from class: bs
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        builder.show();
    }

    public static /* synthetic */ void R2(dx0 dx0Var, DialogInterface dialogInterface, int i) {
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    private void f3(Menu menu) {
        MenuItem add = menu.add(0, c12.p2, 0, R1().getString(x12.h1));
        add.setIcon(new v10(R1()).c(u02.g));
        add.setEnabled(this.P0.a());
        add.setShowAsAction(6);
        View actionView = add.getActionView();
        if (actionView != null) {
            actionView.setContentDescription(i0().getString(x12.F0));
        }
    }

    private jl1 j3(int i) {
        sk1 a2 = this.O0.a(i);
        if (a2 == null) {
            return null;
        }
        int s = a2.s();
        if (s == c12.M2 || s == c12.S2) {
            return new jl1.a().g(s, true).a();
        }
        return null;
    }

    private void k3(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("NAV_PUSH_MESSAGES");
        if (bundle2 != null) {
            bundle.remove("NAV_PUSH_MESSAGES");
            int i = this.y0.a() ? c12.z0 : c12.v0;
            this.O0.b(i, c12.S2, bundle2, j3(i));
            return;
        }
        Bundle bundle3 = bundle.getBundle("NAV_CHAT_MESSAGES");
        if (bundle3 != null) {
            bundle.remove("NAV_CHAT_MESSAGES");
            int i2 = this.y0.a() ? c12.z0 : c12.v0;
            this.O0.b(i2, c12.M2, bundle3, j3(i2));
            return;
        }
        Bundle bundle4 = bundle.getBundle("NAV_ACTION_SEND");
        if (bundle4 != null) {
            bundle.remove("NAV_ACTION_SEND");
            int i3 = c12.v0;
            this.O0.b(i3, c12.O2, bundle4, j3(i3));
        } else {
            Bundle bundle5 = bundle.getBundle("NAV_LOGIN_SCREEN");
            if (bundle5 != null) {
                bundle.remove("NAV_LOGIN_SCREEN");
                this.U0.b(bundle5.getBoolean("registration"));
            }
        }
    }

    private void l3() {
        this.W0.q(H());
    }

    private void m3() {
        this.V0.a(new c());
    }

    private void o3() {
        this.Z0 = (y) new androidx.lifecycle.f0(this).b(y.class);
        E().a(this.Z0);
        this.Z0.A().j(t0(), new yp1() { // from class: es
            @Override // defpackage.yp1
            public final void d(Object obj) {
                c0.this.A3((r42) obj);
            }
        });
        this.Z0.B().j(t0(), new yp1() { // from class: fs
            @Override // defpackage.yp1
            public final void d(Object obj) {
                c0.this.B3((y.c) obj);
            }
        });
        this.Z0.V(this.L0).O(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p3(DialogInterface dialogInterface, int i) {
        this.T0.b(i);
        this.M0.X0();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q3(DialogInterface dialogInterface, int i) {
        this.Z0.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r3(ChatDialog chatDialog) {
        if (this.M0.F(chatDialog)) {
            this.Q0.b(new c61().a(chatDialog.type));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s3(String str) {
        this.N0.deleteAllInGroup(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.a1.N(false);
        this.Z0.P();
        this.Q0.a("MQL5 Logout");
        if (this.y0.a()) {
            this.O0.d(c12.z0, c12.P2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3() {
        this.Z0.P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3() {
        P3(R1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(DialogInterface dialogInterface, int i) {
        this.Z0.T();
    }

    private void x3() {
        this.Q0.a("Account Delete Failed");
        AlertDialog.Builder builder = new AlertDialog.Builder(R1());
        builder.setTitle(x12.L);
        builder.setNegativeButton(x12.A1, (DialogInterface.OnClickListener) null);
        builder.create().show();
    }

    protected void D3() {
        this.O0.d(this.y0.a() ? c12.z0 : c12.v0, c12.G2, null);
    }

    protected void E3() {
        if (this.y0.a()) {
            this.O0.d(c12.z0, c12.P2, null);
        }
    }

    protected void F3(boolean z, boolean z2) {
        if (z2) {
            this.Q0.a(z ? "Chats Register Click" : "Chats Signin Click");
        }
        this.U0.b(z);
    }

    protected void G3() {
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

    protected void H3() {
        ((bh1) this.S0.get()).h("https://www.mql5.com/" + this.R0.a(Q1().getResources().getConfiguration().locale) + "/users/" + this.M0.C()).g("chat").e("profile").f(Q1());
    }

    protected void I3() {
        int a2 = this.T0.a();
        AlertDialog.Builder builder = new AlertDialog.Builder(R1());
        builder.setSingleChoiceItems(new String[]{"auto", "msg1.mql5.com:443", "msg2.mql5.com:443", "msg3.mql5.com:443", "msg4.mql5.com:443"}, a2, new DialogInterface.OnClickListener() { // from class: ks
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.p3(dialogInterface, i);
            }
        });
        builder.show();
    }

    public void M3(w wVar) {
        if (wVar instanceof w.a) {
            L3(((w.a) wVar).d());
        }
        if (wVar instanceof w.b) {
            w.b bVar = (w.b) wVar;
            K3(bVar.f(), bVar.d());
        }
    }

    protected void N3() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Q1());
        builder.setMessage(p0(x12.M, this.M0.C()));
        builder.setPositiveButton(x12.e1, new DialogInterface.OnClickListener() { // from class: gs
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.this.t3(dialogInterface, i);
            }
        });
        builder.setNegativeButton(x12.d, new DialogInterface.OnClickListener() { // from class: hs
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        builder.show();
    }

    protected void O3() {
        kx q3 = new kx().p3(new dx0() { // from class: net.metaquotes.channels.a0
            @Override // defpackage.dx0
            public final void a() {
                c0.this.H3();
            }
        }).n3(new dx0() { // from class: net.metaquotes.channels.b0
            @Override // defpackage.dx0
            public final void a() {
                c0.this.D3();
            }
        }).o3(new dx0() { // from class: is
            @Override // defpackage.dx0
            public final void a() {
                c0.this.u3();
            }
        }).q3(new dx0() { // from class: js
            @Override // defpackage.dx0
            public final void a() {
                c0.this.v3();
            }
        });
        q3.z2(c22.g, c22.e);
        q3.B2(M(), q3.q0());
    }

    protected void Q3(String str, String str2, final dx0 dx0Var) {
        AlertDialog.Builder builder = new AlertDialog.Builder(Q1());
        builder.setMessage(str);
        builder.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: cs
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c0.R2(dx0.this, dialogInterface, i);
            }
        });
        builder.setNegativeButton(x12.d, new DialogInterface.OnClickListener() { // from class: ds
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        builder.show();
    }

    protected void R3(Object obj) {
        final ux0 C2 = new ux0().C2(u02.q, j02.u);
        C2.D2(p0(x12.E, obj instanceof ChatDialog ? ((ChatDialog) obj).name : "??")).E2(o0(x12.A1), new View.OnClickListener() { // from class: vr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ux0.this.n2();
            }
        });
        C2.B2(c0(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(i3(), viewGroup, false);
    }

    protected void S3(long j, z.b bVar) {
        int d0 = this.c1.d0(j);
        if (d0 != -1) {
            this.c1.p(d0, bVar);
        }
    }

    protected void T3(PushDialogItem pushDialogItem, z.b bVar) {
        int g0 = this.c1.g0(new x().c(pushDialogItem));
        if (g0 != -1) {
            this.c1.p(g0, bVar);
        }
    }

    protected void U3(long j, z.b bVar) {
        int e0 = this.c1.e0(j);
        if (e0 != -1) {
            this.c1.p(e0, bVar);
        }
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void V0() {
        yw0 yw0Var = this.V0;
        if (yw0Var != null) {
            yw0Var.b();
        }
        super.V0();
    }

    public void g3(Menu menu) {
        MenuItem add = menu.add(0, c12.t2, 0, x12.W0);
        add.setIcon(new v10(R1()).c(u02.M));
        add.setShowAsAction(6);
        View actionView = add.getActionView();
        if (actionView != null) {
            actionView.setContentDescription(i0().getString(x12.I0));
        }
    }

    public void h3(Menu menu) {
        MenuItem add = menu.add(0, c12.r2, 0, x12.L0);
        add.setIcon(new v10(R1()).c(u02.z));
        add.setShowAsAction(2);
        g3(menu);
        if (this.Z0.F()) {
            f3(menu);
            menu.add(0, c12.u2, 0, x12.D1);
        }
        if (!this.X0.b().isEmpty()) {
            menu.add(0, c12.o2, 0, x12.o);
        }
        if (this.Z0.F() || this.Z0.G()) {
            menu.add(0, c12.s2, 0, x12.e1);
        }
        if (this.M0.J(131729415060816386L) != null) {
            menu.add(0, c12.m2, 0, "Access point");
        }
    }

    protected abstract int i3();

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        k3(L());
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        n3();
        z zVar = new z(this.M0, this.N0);
        this.c1 = zVar;
        zVar.p0(this.f1);
        this.c1.q0(new nk2(false, true, true), this.g1);
        this.d1 = view.findViewById(c12.b2);
        this.e1 = view.findViewById(c12.e1);
        RecyclerView recyclerView = (RecyclerView) s2(c12.o3);
        this.b1 = recyclerView;
        recyclerView.setAdapter(this.c1);
        this.b1.setItemAnimator(null);
        o3();
        m3();
        l3();
    }

    protected void n3() {
        Bundle L = L();
        if (L != null) {
            this.L0 = L.getInt("ChatDialogsType", -1);
        }
    }

    public void y3(w wVar) {
        z3(wVar, null);
    }

    public void z3(w wVar, Long l) {
        ChatDialog chatDialog;
        Integer num;
        Bundle bundle = new Bundle();
        if (wVar instanceof w.a) {
            chatDialog = ((w.a) wVar).d();
            num = Integer.valueOf(c12.M2);
            bundle.putLong("chat_id", chatDialog.id);
            if (l != null) {
                bundle.putLong("scroll_to_message_id", l.longValue());
            }
        } else if (wVar instanceof w.b) {
            num = Integer.valueOf(c12.S2);
            bundle.putString("PUSH_GROUP", ((w.b) wVar).d());
            chatDialog = null;
        } else {
            chatDialog = null;
            num = null;
        }
        this.Z0.U(chatDialog);
        if (num != null) {
            int i = this.y0.a() ? c12.z0 : c12.v0;
            sk1 a2 = this.O0.a(i);
            this.O0.b(i, num.intValue(), bundle, a2 != null ? new jl1.a().g(a2.s(), false).a() : null);
        }
    }
}
