package defpackage;

import android.app.AlertDialog;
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
import defpackage.qi0;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.d2;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mp extends yv0 {
    d2 M0;
    t92 N0;
    r4 O0;
    sb P0;
    gm1 Q0;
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
    private xy i1;
    private long j1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.M0.F(chatDialog);
        this.O0.b(new c61().a(chatDialog.type));
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(ChatDialog chatDialog, View view) {
        if (chatDialog.isClosed()) {
            this.M0.x(this.j1);
        } else {
            this.M0.w(this.j1);
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(ChatUser chatUser, ChatDialog chatDialog, View view) {
        if (this.P0.c(chatUser)) {
            p3(chatUser);
        } else {
            L3(chatUser, chatDialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(ChatUser chatUser, View view) {
        O3(chatUser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(ChatUser chatUser, final ChatDialog chatDialog, DialogInterface dialogInterface, int i) {
        q3(chatUser, new dx0() { // from class: cp
            @Override // defpackage.dx0
            public final void a() {
                mp.this.G3(chatDialog);
            }
        });
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(ChatUser chatUser, DialogInterface dialogInterface, int i) {
        p3(chatUser);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3(ChatDialog chatDialog) {
        this.Q0.e();
        this.M0.F(chatDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H3(qi0 qi0Var, DialogInterface dialogInterface, int i) {
        int i2;
        dialogInterface.dismiss();
        ChatDialog J = this.M0.J(this.j1);
        if (J == null) {
            return;
        }
        if (i == 4) {
            this.M0.G(J, qi0Var);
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
            this.M0.p(J, qi0Var, i2);
        }
    }

    private void I3(List list) {
        K2(this.g1);
        o5.l(S1());
        this.i1.S(list);
        this.V0.setText(p0(x12.z0, String.valueOf(list.size() - 4)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K3(qi0.a aVar) {
        dm y3 = new dm().x3(this.j1).A3(aVar).y3(new xo(this));
        y3.B2(M(), y3.J2());
    }

    private void L3(final ChatUser chatUser, final ChatDialog chatDialog) {
        new sc1(R1(), c22.b).p(p0(x12.n, chatUser.name)).B(x12.l, new DialogInterface.OnClickListener() { // from class: ap
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                mp.this.F3(chatUser, dialogInterface, i);
            }
        }).l(x12.m, new DialogInterface.OnClickListener() { // from class: bp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                mp.this.E3(chatUser, chatDialog, dialogInterface, i);
            }
        }).q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M3(final qi0 qi0Var) {
        if (this.R0.r(qi0Var)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(H());
            int i = qi0Var.a()[0];
            builder.setTitle(x12.T).setSingleChoiceItems(new CharSequence[]{o0(x12.g), o0(x12.Q), o0(x12.B0), o0(x12.X), o0(x12.Y)}, i != 1 ? i != 3 ? i != 7 ? 3 : 0 : 1 : 2, new DialogInterface.OnClickListener() { // from class: zo
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    mp.this.H3(qi0Var, dialogInterface, i2);
                }
            });
            builder.setNegativeButton(x12.d, (DialogInterface.OnClickListener) null);
            builder.create().show();
        }
    }

    private void N3() {
        gq R3 = new gq().Q3(this.j1).R3(new xo(this));
        R3.B2(M(), R3.J2());
    }

    private void O3(ChatUser chatUser) {
        kn l3 = new kn().l3(chatUser);
        l3.B2(M(), l3.q0());
    }

    private void o3() {
        if (this.N0.a()) {
            this.G0.setMinimumHeight((int) (pf1.c() / 2.0f));
        }
    }

    private void p3(ChatUser chatUser) {
        q3(chatUser, null);
    }

    private void q3(final ChatUser chatUser, final dx0 dx0Var) {
        o5.m(this.G0, 100);
        S2(this.g1);
        this.P0.d(chatUser, !r0.c(chatUser), new sx0() { // from class: yo
            @Override // defpackage.sx0
            public final void a(Object obj) {
                mp.this.u3(chatUser, dx0Var, (Boolean) obj);
            }
        });
    }

    private void r3() {
        this.h1 = (RecyclerView) G2(c12.o3);
        this.i1 = new xy(this.M0).Z(new sx0() { // from class: dp
            @Override // defpackage.sx0
            public final void a(Object obj) {
                mp.this.K3((qi0.a) obj);
            }
        }).a0(new sx0() { // from class: ep
            @Override // defpackage.sx0
            public final void a(Object obj) {
                mp.this.M3((qi0) obj);
            }
        });
        this.h1.setItemAnimator(null);
        this.h1.setAdapter(this.i1);
    }

    private void s3() {
        this.R0 = (a1) new f0(this).b(a1.class);
        E().a(this.R0);
        this.R0.z().j(t0(), new yp1() { // from class: vo
            @Override // defpackage.yp1
            public final void d(Object obj) {
                mp.this.v3((v) obj);
            }
        });
        this.R0.K(this.j1).D();
    }

    private void t3() {
        final ChatUser l1;
        this.S0 = (ImageView) G2(c12.m);
        this.T0 = (ImageView) G2(c12.F4);
        this.U0 = (TextView) G2(c12.k4);
        int i = c12.V3;
        this.V0 = (TextView) G2(i);
        this.W0 = (TextView) G2(c12.I0);
        this.X0 = (TextView) G2(c12.z3);
        this.Y0 = (TextView) G2(c12.p0);
        this.Z0 = (TextView) G2(c12.p);
        this.a1 = (TextView) G2(c12.X1);
        this.b1 = (LinearLayout) G2(c12.s0);
        this.c1 = (RelativeLayout) G2(c12.D);
        this.d1 = (RelativeLayout) G2(c12.A);
        this.e1 = (RelativeLayout) G2(c12.E);
        this.f1 = (SwitchCompat) G2(c12.Y3);
        this.g1 = (ProgressBar) G2(c12.b2);
        G2(c12.C).setOnClickListener(new View.OnClickListener() { // from class: fp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mp.this.w3(view);
            }
        });
        final ChatDialog J = this.M0.J(this.j1);
        if (J == null) {
            n2();
            return;
        }
        boolean z = !J.isPrivate() && J.hasPermissionAdmin();
        uo2.c(this.U0, J.name);
        if (z && !J.isClosed()) {
            uo2.a(this.U0, Integer.valueOf(u02.C));
            G2(c12.u0).setOnClickListener(new View.OnClickListener() { // from class: gp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mp.this.x3(view);
                }
            });
            G2(i).setOnClickListener(new View.OnClickListener() { // from class: hp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mp.this.y3(view);
                }
            });
        }
        T2(this.T0, J.isVerified());
        uo2.c(this.W0, J.description);
        uo2.c(this.a1, J.links);
        nm.b(J).c(this.S0).e();
        T2(this.V0, J.isChannel() || J.isGroup());
        this.V0.setText(p0(x12.z0, String.valueOf(J.totalUsers)));
        if (J.isPreSubscribe()) {
            return;
        }
        S2(this.b1);
        this.f1.setChecked(J.isMuted());
        this.f1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ip
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                mp.this.z3(J, compoundButton, z2);
            }
        });
        int i2 = x12.M0;
        if (!J.isPrivate()) {
            if (J.isChannel()) {
                i2 = x12.G;
            } else if (J.isGroup()) {
                i2 = x12.H;
            }
        }
        this.X0.setText(i2);
        this.X0.setOnClickListener(new View.OnClickListener() { // from class: jp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mp.this.A3(J, view);
            }
        });
        if (z) {
            this.Y0.setText(J.isClosed() ? x12.Z : x12.s);
            S2(this.c1);
            this.c1.setOnClickListener(new View.OnClickListener() { // from class: kp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mp.this.B3(J, view);
                }
            });
        }
        if (!J.isPrivate() || (l1 = this.M0.l1(J.titleUser)) == null) {
            return;
        }
        boolean c = this.P0.c(l1);
        this.Z0.setText(c ? x12.t0 : x12.l);
        S2(this.d1);
        this.d1.setOnClickListener(new View.OnClickListener() { // from class: lp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mp.this.C3(l1, J, view);
            }
        });
        uo2.a(this.U0, c ? Integer.valueOf(u02.v) : null);
        S2(this.e1);
        this.e1.setOnClickListener(new View.OnClickListener() { // from class: wo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mp.this.D3(l1, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(ChatUser chatUser, dx0 dx0Var, Boolean bool) {
        o5.m(this.G0, 100);
        K2(this.g1);
        this.Z0.setText(this.P0.c(chatUser) ? x12.t0 : x12.l);
        uo2.a(this.U0, this.P0.c(chatUser) ? Integer.valueOf(u02.v) : null);
        if (!bool.booleanValue()) {
            P2(x12.L);
        }
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(v vVar) {
        int i = a.a[vVar.a.ordinal()];
        if (i == 1) {
            S2(this.g1);
        } else if (i == 2) {
            I3((List) vVar.b);
        } else {
            if (i != 3) {
                return;
            }
            P2(x12.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        N3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        N3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(ChatDialog chatDialog, CompoundButton compoundButton, boolean z) {
        this.M0.L(chatDialog, z);
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.d;
    }

    @Override // defpackage.cg
    public String J2() {
        return mp.class.getSimpleName();
    }

    public mp J3(long j) {
        this.j1 = j;
        return this;
    }

    @Override // defpackage.cg
    protected void M2() {
        t3();
        r3();
        s3();
        o3();
    }
}
