package net.metaquotes.channels;

import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a3;
import defpackage.b22;
import defpackage.be0;
import defpackage.ff;
import defpackage.hb2;
import defpackage.j3;
import defpackage.jf1;
import defpackage.m3;
import defpackage.ma2;
import defpackage.mm;
import defpackage.mr;
import defpackage.nl;
import defpackage.oq2;
import defpackage.p11;
import defpackage.py1;
import defpackage.qy1;
import defpackage.tn1;
import defpackage.y72;
import defpackage.za2;
import defpackage.zx1;
import net.metaquotes.channels.ChatDialogsFragmentMt5;
import net.metaquotes.channels.i0;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatDialogsFragmentMt5 extends p1 {
    e2 k1;
    oq2 l1;
    jf1 m1;
    y72 n1;
    mm o1;
    tn1 p1;
    mr q1;
    b22 r1;
    private final m3 s1;
    private View t1;
    private View u1;
    private View v1;
    private ImageView w1;
    private TextView x1;
    private final be0 y1;
    private final qy1 z1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        a() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Pair pair) {
            ChatDialogsFragmentMt5.this.B3((w) pair.first, (Long) pair.second);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i0.a.values().length];
            a = iArr;
            try {
                iArr[i0.a.UPDATE_DIALOG_USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[i0.a.UPDATE_DIALOG_AVATAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[i0.a.UPDATE_UNREAD_DIALOG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[i0.a.UPDATE_UNREAD_PUSH_DIALOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[i0.a.UPDATE_TOOLBAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[i0.a.STATE_OLD_CLIENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[i0.a.STATE_UNREGISTERED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[i0.a.STATE_REGISTERED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[i0.a.STATE_NEED_LOGIN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[i0.a.UNSUBSCRIBE_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[i0.a.UNSUBSCRIBE_SUCCESS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[i0.a.SUBSCRIBE_SUCCESS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public ChatDialogsFragmentMt5() {
        super(2);
        this.s1 = F(new j3(), new a3() { // from class: jt
            @Override // defpackage.a3
            public final void a(Object obj) {
                ChatDialogsFragmentMt5.a4((Boolean) obj);
            }
        });
        this.y1 = new be0();
        this.z1 = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        H3(false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        H3(true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h4(View view) {
        P3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j4() {
        RecyclerView recyclerView = this.b1;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.c1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        view.addOnLayoutChangeListener(this.y1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l4(i0 i0Var) {
        switch (b.a[i0Var.a.ordinal()]) {
            case 1:
                W3(((Long) i0Var.b).longValue(), z.b.USER);
                break;
            case 2:
                U3(((Long) i0Var.b).longValue(), z.b.ICON);
                break;
            case 3:
                U3(((Long) i0Var.b).longValue(), z.b.UNREAD_MARK);
                break;
            case 4:
                V3((PushDialogItem) i0Var.b, z.b.UNREAD_MARK);
                break;
            case 5:
                q4();
                break;
            case 6:
            case 7:
            case 8:
                q4();
                p4(i0Var.a);
                break;
            case 9:
                H3(false, false);
                break;
            case 10:
                T3(i0Var.b);
                break;
            case 11:
                G3();
                break;
            case 12:
                this.Z0.H(true);
                break;
        }
    }

    private void m4() {
        if (this.y0.a()) {
            this.O0.d(ma2.t0, ma2.T, new nl().a());
        } else {
            this.O0.d(ma2.s0, ma2.T, null);
        }
    }

    private void n4() {
        if (Build.VERSION.SDK_INT < 33 || this.r1.c()) {
            return;
        }
        this.s1.a("android.permission.POST_NOTIFICATIONS");
    }

    private void o4() {
        this.a1.N(!r0.j());
        if (!this.a1.j() || this.Z0.y()) {
            return;
        }
        this.a1.z();
        this.a1.M(1);
    }

    private void p4(i0.a aVar) {
        int i = b.a[aVar.ordinal()];
        if (i == 6) {
            x2(this.t1, this.u1);
            O2(this.v1);
            return;
        }
        if (i == 7) {
            x2(this.t1, this.v1);
            O2(this.u1);
        } else {
            if (i != 8) {
                return;
            }
            x2(this.u1, this.v1);
            P2(this.t1, this.y0.a());
            Q2(this.w1, this.x1);
            this.x1.setText(this.Z0.s());
            this.w1.setImageDrawable(this.Z0.r(R1()));
        }
    }

    private void q4() {
        B2();
        if (this.y0.a()) {
            L2(this.Z0.q(), this.Z0.y());
        } else if (this.Z0.w()) {
            I2(this.Z0.s());
        } else {
            H2(hb2.G1);
        }
    }

    @Override // net.metaquotes.channels.n
    public void E2(Menu menu, MenuInflater menuInflater) {
        j3(menu);
    }

    @Override // net.metaquotes.channels.c0, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void V0() {
        View s0 = s0();
        if (s0 != null && this.y0.a()) {
            s0.removeOnLayoutChangeListener(this.y1);
        }
        super.V0();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == ma2.k2 && this.Z0.y()) {
            m4();
            return true;
        }
        if (itemId == ma2.o2) {
            o4();
            return true;
        }
        if (itemId == ma2.m2) {
            this.l1.c(Q1());
            n4();
            return true;
        }
        if (itemId == ma2.n2) {
            P3();
            return true;
        }
        if (itemId == ma2.j2) {
            F3();
            return true;
        }
        if (itemId == ma2.p2) {
            Q3();
            return true;
        }
        if (itemId != ma2.h2) {
            return true;
        }
        K3();
        return true;
    }

    @Override // net.metaquotes.channels.c0
    protected int k3() {
        return za2.s;
    }

    @Override // net.metaquotes.channels.c0, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        K2();
        q4();
    }

    @Override // net.metaquotes.channels.c0, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(final View view, Bundle bundle) {
        super.n1(view, bundle);
        e1.j(this.b1).c().a();
        ff ffVar = new ff(Q1(), R1(), view, this.k1, this.N0, this.q1, this.X0);
        this.a1 = ffVar;
        ffVar.O();
        this.a1.K();
        this.a1.L(this.z1);
        this.u1 = view.findViewById(ma2.r3);
        this.t1 = view.findViewById(ma2.e2);
        this.v1 = view.findViewById(ma2.O2);
        this.w1 = (ImageView) view.findViewById(ma2.t4);
        this.x1 = (TextView) view.findViewById(ma2.u4);
        view.findViewById(ma2.Z1).setOnClickListener(new View.OnClickListener() { // from class: kt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.f4(view2);
            }
        });
        view.findViewById(ma2.q3).setOnClickListener(new View.OnClickListener() { // from class: lt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.g4(view2);
            }
        });
        this.t1.setOnClickListener(new View.OnClickListener() { // from class: mt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.h4(view2);
            }
        });
        view.findViewById(ma2.s4).setOnClickListener(new View.OnClickListener() { // from class: nt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.i4(view2);
            }
        });
        this.y1.c(new p11() { // from class: ot
            @Override // defpackage.p11
            public final void a() {
                ChatDialogsFragmentMt5.this.j4();
            }
        });
        view.post(new Runnable() { // from class: pt
            @Override // java.lang.Runnable
            public final void run() {
                ChatDialogsFragmentMt5.this.k4(view);
            }
        });
        this.Z0.v().j(t0(), new zx1() { // from class: qt
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatDialogsFragmentMt5.this.l4((i0) obj);
            }
        });
        if (this.y0.a()) {
            this.O0.d(ma2.w0, ma2.K2, null);
        }
        this.Z0.U();
    }

    @Override // net.metaquotes.channels.n
    protected boolean r2() {
        return false;
    }

    public static /* synthetic */ void a4(Boolean bool) {
    }
}
