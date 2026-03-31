package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dl0;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.e2;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class eq extends l01 {
    e2 M0;
    pk2 N0;
    l4 O0;
    wb P0;
    ss1 Q0;
    private a1 R0;
    private ImageView S0;
    private ImageView T0;
    private TextView U0;
    private TextView V0;
    private TextView W0;
    private TextView X0;
    private TextView Y0;
    private TextView Z0;
    private TextView a1;
    private LinearLayout b1;
    private RelativeLayout c1;
    private RelativeLayout d1;
    private RelativeLayout e1;
    private SwitchCompat f1;
    private ProgressBar g1;
    private RecyclerView h1;
    private pz i1;
    private long j1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v.a.values().length];
            a = iArr;
            try {
                iArr[v.a.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v.a.USERS_LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[v.a.ACCESS_SET_BANNED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3(ChatDialog chatDialog, View view) {
        if (chatDialog.isClosed()) {
            this.M0.x(this.j1);
        } else {
            this.M0.w(this.j1);
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(ChatUser chatUser, ChatDialog chatDialog, View view) {
        if (this.P0.c(chatUser)) {
            o3(chatUser);
        } else {
            K3(chatUser, chatDialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(ChatUser chatUser, View view) {
        N3(chatUser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(ChatUser chatUser, final ChatDialog chatDialog, DialogInterface dialogInterface, int i) {
        p3(chatUser, new p11() { // from class: up
            @Override // defpackage.p11
            public final void a() {
                eq.this.F3(chatDialog);
            }
        });
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(ChatUser chatUser, DialogInterface dialogInterface, int i) {
        o3(chatUser);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(ChatDialog chatDialog) {
        this.Q0.e();
        this.M0.F(chatDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3(dl0 dl0Var, DialogInterface dialogInterface, int i) {
        int i2;
        dialogInterface.dismiss();
        ChatDialog J = this.M0.J(this.j1);
        if (J == null) {
            return;
        }
        if (i == 4) {
            this.M0.G(J, dl0Var);
            return;
        }
        if (i != 0 || J.hasPermissionAdmin()) {
            if (i != 0) {
                i2 = 3;
                if (i != 1) {
                    if (i == 2) {
                        i2 = 1;
                    } else if (i != 3) {
                        return;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                i2 = 7;
            }
            this.M0.p(J, dl0Var, i2);
        }
    }

    private void H3(List list) {
        J2(this.g1);
        p5.l(S1());
        this.i1.S(list);
        this.V0.setText(p0(hb2.z0, String.valueOf(list.size() - 4)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J3(dl0.a aVar) {
        vm x3 = new vm().w3(this.j1).z3(aVar).x3(new pp(this));
        x3.A2(M(), x3.I2());
    }

    private void K3(final ChatUser chatUser, final ChatDialog chatDialog) {
        new zh1(R1()).u(p0(hb2.n, chatUser.name)).K(hb2.l, new DialogInterface.OnClickListener() { // from class: sp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                eq.this.E3(chatUser, dialogInterface, i);
            }
        }).M(hb2.m, new DialogInterface.OnClickListener() { // from class: tp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                eq.this.D3(chatUser, chatDialog, dialogInterface, i);
            }
        }).w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L3(final dl0 dl0Var) {
        if (this.R0.k(dl0Var)) {
            zh1 zh1Var = new zh1(H());
            int i = dl0Var.a()[0];
            zh1Var.R(hb2.T).Q(new CharSequence[]{o0(hb2.g), o0(hb2.Q), o0(hb2.B0), o0(hb2.X), o0(hb2.Y)}, i != 1 ? i != 3 ? i != 7 ? 3 : 0 : 1 : 2, new DialogInterface.OnClickListener() { // from class: rp
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    eq.this.G3(dl0Var, dialogInterface, i2);
                }
            });
            zh1Var.I(hb2.d, null);
            zh1Var.a().show();
        }
    }

    private void M3() {
        yq Q3 = new yq().P3(this.j1).Q3(new pp(this));
        Q3.A2(M(), Q3.I2());
    }

    private void N3(ChatUser chatUser) {
        co k3 = new co().k3(chatUser);
        k3.A2(M(), k3.q0());
    }

    private void n3() {
        if (this.N0.a()) {
            this.G0.setMinimumHeight((int) (nl1.c() / 2.0f));
        }
    }

    private void o3(ChatUser chatUser) {
        p3(chatUser, null);
    }

    private void p3(final ChatUser chatUser, final p11 p11Var) {
        p5.m(this.G0, 100);
        R2(this.g1);
        this.P0.d(chatUser, !r0.c(chatUser), new e21() { // from class: qp
            @Override // defpackage.e21
            public final void a(Object obj) {
                eq.this.t3(chatUser, p11Var, (Boolean) obj);
            }
        });
    }

    private void q3() {
        this.h1 = (RecyclerView) F2(ma2.j3);
        this.i1 = new pz(this.M0).Z(new e21() { // from class: vp
            @Override // defpackage.e21
            public final void a(Object obj) {
                eq.this.J3((dl0.a) obj);
            }
        }).a0(new e21() { // from class: wp
            @Override // defpackage.e21
            public final void a(Object obj) {
                eq.this.L3((dl0) obj);
            }
        });
        this.h1.setItemAnimator(null);
        this.h1.setAdapter(this.i1);
    }

    private void r3() {
        a1 a1Var = (a1) new f0(this).b(a1.class);
        this.R0 = a1Var;
        a1Var.s().j(t0(), new zx1() { // from class: np
            @Override // defpackage.zx1
            public final void d(Object obj) {
                eq.this.u3((v) obj);
            }
        });
        this.R0.D(this.j1).w();
    }

    private void s3() {
        final ChatUser l1;
        this.S0 = (ImageView) F2(ma2.m);
        this.T0 = (ImageView) F2(ma2.z4);
        this.U0 = (TextView) F2(ma2.e4);
        int i = ma2.P3;
        this.V0 = (TextView) F2(i);
        this.W0 = (TextView) F2(ma2.F0);
        this.X0 = (TextView) F2(ma2.u3);
        this.Y0 = (TextView) F2(ma2.m0);
        this.Z0 = (TextView) F2(ma2.p);
        this.a1 = (TextView) F2(ma2.S1);
        this.b1 = (LinearLayout) F2(ma2.p0);
        this.c1 = (RelativeLayout) F2(ma2.B);
        this.d1 = (RelativeLayout) F2(ma2.y);
        this.e1 = (RelativeLayout) F2(ma2.C);
        this.f1 = (SwitchCompat) F2(ma2.S3);
        this.g1 = (ProgressBar) F2(ma2.W1);
        F2(ma2.A).setOnClickListener(new View.OnClickListener() { // from class: xp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                eq.this.v3(view);
            }
        });
        final ChatDialog J = this.M0.J(this.j1);
        if (J == null) {
            n2();
            return;
        }
        boolean z = !J.isPrivate() && J.hasPermissionAdmin();
        w03.c(this.U0, J.name);
        if (z && !J.isClosed()) {
            w03.a(this.U0, Integer.valueOf(ea2.B));
            F2(ma2.r0).setOnClickListener(new View.OnClickListener() { // from class: yp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    eq.this.w3(view);
                }
            });
            F2(i).setOnClickListener(new View.OnClickListener() { // from class: zp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    eq.this.x3(view);
                }
            });
        }
        S2(this.T0, J.isVerified());
        w03.c(this.W0, J.description);
        w03.c(this.a1, J.links);
        fn.b(J).c(this.S0).e();
        S2(this.V0, J.isChannel() || J.isGroup());
        this.V0.setText(p0(hb2.z0, String.valueOf(J.totalUsers)));
        if (J.isPreSubscribe()) {
            return;
        }
        R2(this.b1);
        this.f1.setChecked(J.isMuted());
        this.f1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: aq
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                eq.this.y3(J, compoundButton, z2);
            }
        });
        int i2 = hb2.M0;
        if (!J.isPrivate()) {
            if (J.isChannel()) {
                i2 = hb2.G;
            } else if (J.isGroup()) {
                i2 = hb2.H;
            }
        }
        this.X0.setText(i2);
        this.X0.setOnClickListener(new View.OnClickListener() { // from class: bq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                eq.this.z3(J, view);
            }
        });
        if (z) {
            this.Y0.setText(J.isClosed() ? hb2.Z : hb2.s);
            R2(this.c1);
            this.c1.setOnClickListener(new View.OnClickListener() { // from class: cq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    eq.this.A3(J, view);
                }
            });
        }
        if (!J.isPrivate() || (l1 = this.M0.l1(J.titleUser)) == null) {
            return;
        }
        boolean c = this.P0.c(l1);
        this.Z0.setText(c ? hb2.t0 : hb2.l);
        R2(this.d1);
        this.d1.setOnClickListener(new View.OnClickListener() { // from class: dq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                eq.this.B3(l1, J, view);
            }
        });
        w03.a(this.U0, c ? Integer.valueOf(ea2.u) : null);
        R2(this.e1);
        this.e1.setOnClickListener(new View.OnClickListener() { // from class: op
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                eq.this.C3(l1, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3(ChatUser chatUser, p11 p11Var, Boolean bool) {
        p5.m(this.G0, 100);
        J2(this.g1);
        this.Z0.setText(this.P0.c(chatUser) ? hb2.t0 : hb2.l);
        w03.a(this.U0, this.P0.c(chatUser) ? Integer.valueOf(ea2.u) : null);
        if (!bool.booleanValue()) {
            O2(hb2.L);
        }
        if (p11Var != null) {
            p11Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(v vVar) {
        int i = a.a[vVar.a.ordinal()];
        if (i == 1) {
            R2(this.g1);
        } else if (i == 2) {
            H3((List) vVar.b);
        } else {
            if (i != 3) {
                return;
            }
            O2(hb2.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        M3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        M3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(ChatDialog chatDialog, CompoundButton compoundButton, boolean z) {
        this.M0.L(chatDialog, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(ChatDialog chatDialog, View view) {
        this.M0.F(chatDialog);
        this.O0.b(new bb1().a(chatDialog.type));
        n2();
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.d;
    }

    @Override // defpackage.kg
    public String I2() {
        return eq.class.getSimpleName();
    }

    public eq I3(long j) {
        this.j1 = j;
        return this;
    }

    @Override // defpackage.kg
    protected void L2() {
        s3();
        q3();
        r3();
        n3();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        this.R0.G();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        this.R0.H();
    }
}
