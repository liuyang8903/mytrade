package net.metaquotes.channels;

import android.content.res.Configuration;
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
import defpackage.c12;
import defpackage.dx0;
import defpackage.fc0;
import defpackage.h3;
import defpackage.ha1;
import defpackage.if2;
import defpackage.ny1;
import defpackage.oq1;
import defpackage.p12;
import defpackage.pq1;
import defpackage.q3;
import defpackage.sh1;
import defpackage.t3;
import defpackage.tt1;
import defpackage.ul;
import defpackage.uq;
import defpackage.vk;
import defpackage.x12;
import defpackage.xe;
import defpackage.yp1;
import net.metaquotes.channels.ChatDialogsFragmentMt5;
import net.metaquotes.channels.i0;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatDialogsFragmentMt5 extends o1 {
    d2 k1;
    if2 l1;
    ha1 m1;
    ny1 n1;
    ul o1;
    sh1 p1;
    uq q1;
    tt1 r1;
    private final t3 s1;
    private View t1;
    private View u1;
    private View v1;
    private ImageView w1;
    private TextView x1;
    private final fc0 y1;
    private final pq1 z1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements pq1 {
        a() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Pair pair) {
            ChatDialogsFragmentMt5.this.z3((w) pair.first, (Long) pair.second);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.s1 = D(new q3(), new h3() { // from class: qs
            @Override // defpackage.h3
            public final void a(Object obj) {
                ChatDialogsFragmentMt5.Y3((Boolean) obj);
            }
        });
        this.y1 = new fc0();
        this.z1 = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        F3(false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e4(View view) {
        F3(true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        N3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        G3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h4() {
        RecyclerView recyclerView = this.b1;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.c1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        view.addOnLayoutChangeListener(this.y1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j4(i0 i0Var) {
        switch (b.a[i0Var.a.ordinal()]) {
            case 1:
                U3(((Long) i0Var.b).longValue(), z.b.USER);
                break;
            case 2:
                S3(((Long) i0Var.b).longValue(), z.b.ICON);
                break;
            case 3:
                S3(((Long) i0Var.b).longValue(), z.b.UNREAD_MARK);
                break;
            case 4:
                T3((PushDialogItem) i0Var.b, z.b.UNREAD_MARK);
                break;
            case 5:
                p4();
                break;
            case 6:
            case 7:
            case 8:
                p4();
                o4(i0Var.a);
                break;
            case 9:
                F3(false, false);
                break;
            case 10:
                R3(i0Var.b);
                break;
            case 11:
                E3();
                break;
            case 12:
                this.Z0.O(true);
                break;
        }
    }

    private void k4() {
        if (this.y0.a()) {
            this.O0.d(c12.w0, c12.W, new vk().a());
        } else {
            this.O0.d(c12.v0, c12.W, null);
        }
    }

    private void l4() {
        if (Build.VERSION.SDK_INT < 33 || this.r1.c()) {
            return;
        }
        this.s1.a("android.permission.POST_NOTIFICATIONS");
    }

    private void n4() {
        this.a1.N(!r0.j());
        if (!this.a1.j() || this.Z0.F()) {
            return;
        }
        this.a1.z();
        this.a1.M(1);
    }

    private void o4(i0.a aVar) {
        int i = b.a[aVar.ordinal()];
        if (i == 6) {
            w2(this.t1, this.u1);
            M2(this.v1);
            return;
        }
        if (i == 7) {
            w2(this.t1, this.v1);
            M2(this.u1);
        } else {
            if (i != 8) {
                return;
            }
            w2(this.u1, this.v1);
            N2(this.t1, this.y0.a());
            O2(this.w1, this.x1);
            this.x1.setText(this.Z0.z());
            this.w1.setImageDrawable(this.Z0.y(R1()));
        }
    }

    private void p4() {
        A2();
        if (this.y0.a()) {
            J2(this.Z0.x(), this.Z0.F());
        } else if (this.Z0.D()) {
            H2(this.Z0.z());
        } else {
            G2(x12.G1);
        }
    }

    @Override // net.metaquotes.channels.n
    public void D2(Menu menu, MenuInflater menuInflater) {
        h3(menu);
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
        if (itemId == c12.p2 && this.Z0.F()) {
            k4();
            return true;
        }
        if (itemId == c12.t2) {
            n4();
            return true;
        }
        if (itemId == c12.r2) {
            this.l1.c(Q1());
            l4();
            return true;
        }
        if (itemId == c12.s2) {
            N3();
            return true;
        }
        if (itemId == c12.o2) {
            D3();
            return true;
        }
        if (itemId == c12.u2) {
            O3();
            return true;
        }
        if (itemId != c12.m2) {
            return true;
        }
        I3();
        return true;
    }

    @Override // net.metaquotes.channels.c0
    protected int i3() {
        return p12.s;
    }

    @Override // net.metaquotes.channels.c0, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        p4();
    }

    protected void m4() {
        Q1();
    }

    @Override // net.metaquotes.channels.c0, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(final View view, Bundle bundle) {
        super.n1(view, bundle);
        xe xeVar = new xe(Q1(), R1(), view, this.k1, this.N0, this.q1, this.X0);
        this.a1 = xeVar;
        xeVar.O();
        this.a1.K();
        this.a1.L(this.z1);
        this.u1 = view.findViewById(c12.w3);
        this.t1 = view.findViewById(c12.j2);
        this.v1 = view.findViewById(c12.T2);
        this.w1 = (ImageView) view.findViewById(c12.z4);
        this.x1 = (TextView) view.findViewById(c12.A4);
        view.findViewById(c12.e2).setOnClickListener(new View.OnClickListener() { // from class: rs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.d4(view2);
            }
        });
        view.findViewById(c12.v3).setOnClickListener(new View.OnClickListener() { // from class: ss
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.e4(view2);
            }
        });
        this.t1.setOnClickListener(new View.OnClickListener() { // from class: ts
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.f4(view2);
            }
        });
        view.findViewById(c12.y4).setOnClickListener(new View.OnClickListener() { // from class: us
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatDialogsFragmentMt5.this.g4(view2);
            }
        });
        this.y1.c(new dx0() { // from class: vs
            @Override // defpackage.dx0
            public final void a() {
                ChatDialogsFragmentMt5.this.h4();
            }
        });
        view.post(new Runnable() { // from class: ws
            @Override // java.lang.Runnable
            public final void run() {
                ChatDialogsFragmentMt5.this.i4(view);
            }
        });
        m4();
        this.Z0.C().j(t0(), new yp1() { // from class: xs
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatDialogsFragmentMt5.this.j4((i0) obj);
            }
        });
        if (this.y0.a()) {
            this.O0.d(c12.z0, c12.P2, null);
        }
        this.Z0.Z();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public static /* synthetic */ void Y3(Boolean bool) {
    }
}
