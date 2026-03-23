package net.metaquotes.channels;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResult;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import defpackage.ax0;
import defpackage.bu1;
import defpackage.c12;
import defpackage.cf0;
import defpackage.cl;
import defpackage.df0;
import defpackage.dw;
import defpackage.dx0;
import defpackage.dz;
import defpackage.ew;
import defpackage.ff;
import defpackage.gl0;
import defpackage.gm1;
import defpackage.h3;
import defpackage.hf0;
import defpackage.i70;
import defpackage.ix2;
import defpackage.j02;
import defpackage.ju;
import defpackage.k9;
import defpackage.ke1;
import defpackage.kn;
import defpackage.ky;
import defpackage.lm;
import defpackage.m3;
import defpackage.mp;
import defpackage.mr1;
import defpackage.n31;
import defpackage.o3;
import defpackage.o5;
import defpackage.oe0;
import defpackage.oq1;
import defpackage.p12;
import defpackage.p3;
import defpackage.p61;
import defpackage.pe;
import defpackage.pi0;
import defpackage.pq1;
import defpackage.px0;
import defpackage.pz2;
import defpackage.r3;
import defpackage.r4;
import defpackage.re;
import defpackage.rv1;
import defpackage.su;
import defpackage.sx0;
import defpackage.t3;
import defpackage.t92;
import defpackage.tt1;
import defpackage.u02;
import defpackage.ux0;
import defpackage.vr2;
import defpackage.vt;
import defpackage.x12;
import defpackage.xs1;
import defpackage.xy2;
import defpackage.y20;
import defpackage.yp1;
import defpackage.yz2;
import defpackage.z03;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.metaquotes.channels.ChatMessagesFragment;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.paging.ChatMessagesRecyclerView;
import net.metaquotes.channels.v0;
import net.metaquotes.channels.w0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatMessagesFragment extends s1 {
    ax0 L0;
    d2 M0;
    dz N0;
    yz2 O0;
    NotificationsBase P0;
    pz2 Q0;
    gm1 R0;
    r4 S0;
    t92 T0;
    tt1 U0;
    cf0 V0;
    df0 W0;
    DownloadDispatcher X0;
    mr1 Y0;
    n31 Z0;
    y20 a1;
    private v0 e1;
    private ke1 f1;
    private dw g1;
    private ff h1;
    private pe i1;
    private re j1;
    private ChatMessagesRecyclerView k1;
    private RecyclerView l1;
    private ChatMessagesLayoutManager m1;
    private ew n1;
    private hf0 o1;
    private LinearLayout p1;
    private LinearLayout q1;
    private RelativeLayout r1;
    private EditText s1;
    private ImageButton t1;
    private LinearProgressIndicator u1;
    private View v1;
    private View w1;
    private Uri x1;
    private String y1;
    private long z1;
    private final t3 b1 = D(new m3(5), new h3() { // from class: yu
        @Override // defpackage.h3
        public final void a(Object obj) {
            ChatMessagesFragment.this.u4((List) obj);
        }
    });
    private final t3 c1 = D(new r3(), new h3() { // from class: zu
        @Override // defpackage.h3
        public final void a(Object obj) {
            ChatMessagesFragment.this.t4((ActivityResult) obj);
        }
    });
    private final t3 d1 = D(new p3(), new h3() { // from class: av
        @Override // defpackage.h3
        public final void a(Object obj) {
            ChatMessagesFragment.this.z4((Map) obj);
        }
    });
    private long A1 = -1;
    private long B1 = -1;
    private long C1 = -1;
    private long D1 = -1;
    private final Runnable E1 = new a();
    private final Runnable F1 = new b();
    private final gl0 G1 = new gl0(this);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatMessagesFragment chatMessagesFragment = ChatMessagesFragment.this;
            chatMessagesFragment.M2(chatMessagesFragment.v1);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o5.j(ChatMessagesFragment.this.u1, 150);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends RecyclerView.j {
        c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i, int i2) {
            ChatMessagesFragment.this.y4(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i, int i2) {
            ChatMessagesFragment.this.x4(i, i2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d extends RecyclerView.t {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            int S2 = ChatMessagesFragment.this.m1.S2();
            ChatMessagesFragment.this.i1.C(S2 > 0);
            ChatMessagesFragment.this.i1.E(S2);
            ChatMessagesFragment.this.i1.D(S2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements pq1 {
        e() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(i70 i70Var) {
            pi0 b0;
            if (i70Var instanceof ju) {
                int c0 = ChatMessagesFragment.this.n1.c0(((ju) i70Var).g());
                if (c0 == -1 || (b0 = ChatMessagesFragment.this.n1.b0(c0)) == null) {
                    return;
                }
                if (i70Var.c() == c12.e0) {
                    ChatMessagesFragment.this.e1.i0(b0);
                } else if (i70Var.c() == c12.U) {
                    ChatMessagesFragment.this.H4(b0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class f {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w0.a.values().length];
            a = iArr;
            try {
                iArr[w0.a.UPDATE_MESSAGES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[w0.a.UPDATE_TOOLBAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[w0.a.UPDATE_SUBSCRIBE_STATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[w0.a.UPDATE_CONTROL_STATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[w0.a.CHAT_DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[w0.a.FILE_UPLOAD_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[w0.a.LOADING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[w0.a.MESSAGE_DELETE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[w0.a.MESSAGE_SEEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[w0.a.ATTACHMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[w0.a.CHAT_USER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[w0.a.ENRICH_IMAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private void A4(boolean z) {
        K2(z ? x12.b0 : x12.a0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B4() {
        if (!this.L0.d()) {
            this.R0.d(this.T0.a() ? c12.w0 : c12.v0, c12.d0, new cl(this.z1).a());
        } else {
            mp mpVar = new mp();
            mpVar.J3(this.z1);
            mpVar.B2(M(), mpVar.q0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C4(pi0 pi0Var) {
        this.i1.z(this.n1.c0(pi0Var.getId()));
        E4(pi0Var.j().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D4(int i) {
        if (i == x12.N0) {
            androidx.lifecycle.q e2 = this.G1.e(R1());
            p61 t0 = t0();
            final v0 v0Var = this.e1;
            Objects.requireNonNull(v0Var);
            e2.j(t0, new yp1() { // from class: tv
                @Override // defpackage.yp1
                public final void d(Object obj) {
                    v0.this.w((Uri) obj);
                }
            });
            return;
        }
        if (i != x12.P0) {
            this.c1.a(vt.f("*/*"));
        } else if (o3.a.e()) {
            this.b1.a(new bu1.a().b(o3.c.a).a());
        } else {
            this.c1.a(vt.f("image/*"));
        }
    }

    private void E4(long j) {
        final int c0 = this.n1.c0(j);
        if (c0 == -1) {
            this.u1.setAlpha(1.0f);
            this.D1 = j;
            this.n1.h0();
        } else {
            o5.g(this.u1);
            final boolean U2 = this.m1.U2(c0);
            if (!U2) {
                this.m1.D1(c0);
            }
            this.k1.post(new Runnable() { // from class: rv
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.q4(U2, c0);
                }
            });
            this.D1 = -1L;
        }
    }

    private void F3() {
        if (TextUtils.isEmpty(this.s1.getText())) {
            return;
        }
        final String obj = this.s1.getText().toString();
        this.s1.post(new Runnable() { // from class: cv
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessagesFragment.this.U3(obj);
            }
        });
    }

    private void F4() {
        long j = this.C1;
        if (j != -1) {
            int c0 = this.n1.c0(j);
            if (c0 == -1) {
                this.u1.setAlpha(1.0f);
                this.n1.h0();
                return;
            }
            o5.g(this.u1);
            ChatMessagesLayoutManager chatMessagesLayoutManager = this.m1;
            if (c0 < this.n1.a()) {
                c0++;
            }
            chatMessagesLayoutManager.G2(c0, this.k1.getHeight());
            this.C1 = -1L;
        }
    }

    private void G3() {
        new androidx.recyclerview.widget.i(new ky(N(), new ky.a() { // from class: tu
            @Override // ky.a
            public final void a(int i) {
                ChatMessagesFragment.this.V3(i);
            }
        })).m(this.k1);
    }

    private void G4(View view) {
        final lm a3 = new lm().a3(new sx0() { // from class: mv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.D4(((Integer) obj).intValue());
            }
        });
        if (!xy2.d(view)) {
            a3.B2(M(), a3.q0());
        } else {
            xy2.b(Q1(), view);
            view.postDelayed(new Runnable() { // from class: nv
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.r4(a3);
                }
            }, 250L);
        }
    }

    private void H3() {
        long j = this.B1;
        if (j != -1) {
            this.e1.B(j);
        }
        this.B1 = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H4(pi0 pi0Var) {
        kn k3 = new kn().k3(pi0Var);
        k3.B2(M(), k3.q0());
    }

    private void I3() {
        long j = this.A1;
        if (j != -1) {
            this.C1 = j;
            F4();
            this.A1 = -1L;
        }
    }

    private void I4(int i) {
        K2(i == -11 ? x12.y0 : x12.x0);
    }

    private void J3() {
        String str = this.y1;
        if (str != null) {
            this.e1.d0(str);
        } else {
            Uri uri = this.x1;
            if (uri != null) {
                this.e1.c0(uri);
            }
        }
        this.y1 = null;
        this.x1 = null;
    }

    private void J4(pi0 pi0Var, View view, View view2) {
        rv1 rv1Var = new rv1(H(), this.f1);
        rv1Var.u(new e());
        rv1Var.v(view, view2);
        this.f1.s(pi0Var.getId(), this.z1);
    }

    private void K3() {
        ArrayList arrayList = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i < 33 && !this.U0.d() && !e2("android.permission.WRITE_EXTERNAL_STORAGE")) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (i >= 33 && !this.U0.c() && !e2("android.permission.POST_NOTIFICATIONS")) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.d1.a((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    private void K4(Object obj) {
        final ux0 C2 = new ux0().C2(u02.q, j02.u);
        C2.D2(p0(x12.E, obj instanceof ChatDialog ? ((ChatDialog) obj).name : "??")).E2(o0(x12.A1), new View.OnClickListener() { // from class: bv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ux0.this.n2();
            }
        });
        C2.B2(c0(), null);
    }

    private void L3() {
        Bundle L = L();
        if (L != null) {
            this.z1 = L.getLong("chat_id");
            this.B1 = L.getLong("forward_message_id", -1L);
            this.A1 = L.getLong("scroll_to_message_id", -1L);
            this.y1 = L.getString("share_text");
            this.x1 = (Uri) L.getParcelable("share_file_uri");
        }
    }

    private void L4() {
        u2(this.w1);
        N2(this.p1, this.e1.x());
        N2(this.r1, this.e1.T());
        this.r1.setClickable(true);
    }

    private void M3() {
        if (this.T0.a()) {
            return;
        }
        View s2 = s2(c12.s);
        ix2.M0(s2, new vr2(s2, z03.m.d(), z03.m.a(), 1));
        for (View view : Arrays.asList(this.k1, this.i1.f(), this.v1, this.q1)) {
            ix2.M0(view, new vr2(view, z03.m.d(), z03.m.a(), 0, (view.equals(this.v1) || view.equals(this.q1)) ? 0.5f : 1.0f));
        }
    }

    private void N3() {
        if (this.e1.x()) {
            G3();
        }
    }

    private void O3() {
        ChatMessagesRecyclerView chatMessagesRecyclerView = (ChatMessagesRecyclerView) s2(c12.o3);
        this.k1 = chatMessagesRecyclerView;
        ChatMessagesLayoutManager chatMessagesLayoutManager = new ChatMessagesLayoutManager(chatMessagesRecyclerView.getContext());
        this.m1 = chatMessagesLayoutManager;
        this.k1.setLayoutManager(chatMessagesLayoutManager);
        this.n1 = new ew(this.z1, this.M0, this.Q0, this.X0, this.V0, this.W0).m0(new sx0() { // from class: dv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.a4((String) obj);
            }
        }).k0(new sx0() { // from class: fv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.C4((pi0) obj);
            }
        }).i0(new sx0() { // from class: gv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.b4((MessageAttachment) obj);
            }
        }).j0(new sx0() { // from class: hv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.v4((pi0) obj);
            }
        });
        dw k = new dw().n(new sx0() { // from class: iv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.c4((Boolean) obj);
            }
        }).l(new dx0() { // from class: jv
            @Override // defpackage.dx0
            public final void a() {
                ChatMessagesFragment.this.W3();
            }
        }).k(new sx0() { // from class: kv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.Y3((Boolean) obj);
            }
        });
        this.g1 = k;
        this.n1.K(k);
        this.k1.setAdapter(this.n1);
        this.n1.E(new c());
        this.k1.postDelayed(this.E1, 200L);
        this.l1 = (RecyclerView) s2(c12.p3);
        hf0 Z = new hf0().Z(new sx0() { // from class: lv
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatMessagesFragment.this.Z3((k9) obj);
            }
        });
        this.o1 = Z;
        this.l1.setAdapter(Z);
        this.k1.l(new d());
    }

    private void P3(View view) {
        String F = this.e1.F();
        String E = this.e1.E(R1());
        if (this.L0.d()) {
            this.h1 = new ff(Q1(), R1(), view, this.T0.a() ? c12.p4 : c12.o4).K(this.e1.M(R1())).Y(F).Z(this.e1.S() ? Integer.valueOf(u02.T) : null).W(E).Q(new dx0() { // from class: ev
                @Override // defpackage.dx0
                public final void a() {
                    ChatMessagesFragment.this.d4();
                }
            }).L(new dx0() { // from class: pv
                @Override // defpackage.dx0
                public final void a() {
                    ChatMessagesFragment.this.B4();
                }
            });
            if (this.T0.a()) {
                this.h1.y();
                return;
            }
            return;
        }
        J2(this.e1.D(), true);
        if (TextUtils.isEmpty(F)) {
            G2(x12.G1);
        } else {
            H2(F);
            F2(E);
        }
        I2(this.e1.S() ? Integer.valueOf(u02.T) : null);
        if (this.T0.a()) {
            z2(true);
        }
    }

    private void Q3() {
        final long G = this.e1.G();
        if (G != -1) {
            this.n1.l0(G);
            this.k1.post(new Runnable() { // from class: qv
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.e4(G);
                }
            });
        }
        this.e1.g0();
    }

    private void R3(final View view) {
        v0 v0Var = (v0) new androidx.lifecycle.f0(this).b(v0.class);
        this.e1 = v0Var;
        v0Var.f0(this.z1);
        E().a(this.e1);
        this.e1.J().j(t0(), new yp1() { // from class: uv
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatMessagesFragment.this.f4((xs1) obj);
            }
        });
        this.e1.N().j(t0(), new yp1() { // from class: vv
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatMessagesFragment.this.g4(view, (w0) obj);
            }
        });
        this.e1.I().j(t0(), new yp1() { // from class: wv
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatMessagesFragment.this.h4((String) obj);
            }
        });
        this.e1.L().j(t0(), new yp1() { // from class: xv
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatMessagesFragment.this.i4((pi0) obj);
            }
        });
        this.e1.C().j(t0(), new yp1() { // from class: yv
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatMessagesFragment.this.j4((List) obj);
            }
        });
        this.f1 = (ke1) new androidx.lifecycle.f0(this).b(ke1.class);
    }

    private void S3(final View view) {
        EditText editText = (EditText) s2(c12.x2);
        this.s1 = editText;
        editText.addTextChangedListener(new px0() { // from class: zv
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                ox0.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.px0
            public final void q(String str) {
                ChatMessagesFragment.this.k4(str);
            }
        });
        ImageButton imageButton = (ImageButton) s2(c12.M);
        this.t1 = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: aw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatMessagesFragment.this.l4(view2);
            }
        });
        ((ImageButton) s2(c12.z)).setOnClickListener(new View.OnClickListener() { // from class: uu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatMessagesFragment.this.m4(view, view2);
            }
        });
        this.v1 = s2(c12.b2);
        this.u1 = (LinearProgressIndicator) s2(c12.t);
        this.p1 = (LinearLayout) s2(c12.y2);
        this.q1 = (LinearLayout) s2(c12.e1);
        this.w1 = s2(c12.T3);
        RelativeLayout relativeLayout = (RelativeLayout) s2(c12.S3);
        this.r1 = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: vu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatMessagesFragment.this.n4(view2);
            }
        });
        L4();
        this.i1 = new pe(R1(), view).A(new dx0() { // from class: wu
            @Override // defpackage.dx0
            public final void a() {
                ChatMessagesFragment.this.o4();
            }
        });
        this.j1 = new re(R1(), view, this.M0).w(new dx0() { // from class: xu
            @Override // defpackage.dx0
            public final void a() {
                ChatMessagesFragment.this.p4();
            }
        });
        O3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T3() {
        this.t1.setClickable(true);
        this.s1.setAlpha(0.0f);
        o5.i(this.s1);
        this.s1.setHint(x12.T1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U3(String str) {
        this.t1.setClickable(false);
        this.s1.setHint(str);
        EditText editText = this.s1;
        o5.F(editText, -editText.getHeight(), 200, true, new dx0() { // from class: sv
            @Override // defpackage.dx0
            public final void a() {
                ChatMessagesFragment.this.T3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V3(int i) {
        this.e1.i0(this.n1.b0(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W3() {
        I3();
        H3();
        J3();
        Q3();
        this.k1.removeCallbacks(this.E1);
        u2(this.v1);
        N2(this.q1, this.n1.a() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3() {
        if (this.n1.a() > 0) {
            this.k1.removeCallbacks(this.E1);
            u2(this.v1);
            N2(this.q1, this.n1.a() == 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y3(Boolean bool) {
        if (bool.booleanValue()) {
            this.k1.post(new Runnable() { // from class: ov
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.X3();
                }
            });
            return;
        }
        this.k1.removeCallbacks(this.E1);
        u2(this.v1);
        N2(this.q1, this.n1.a() == 0);
        this.e1.g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3(k9 k9Var) {
        this.e1.z(k9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a4(String str) {
        this.O0.a(R1(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4(MessageAttachment messageAttachment) {
        this.Y0.a(this.V0.b(messageAttachment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c4(Boolean bool) {
        if (bool.booleanValue()) {
            this.u1.postDelayed(this.F1, 100L);
        } else {
            this.u1.removeCallbacks(this.F1);
            o5.h(this.u1, 200);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d4() {
        this.R0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e4(long j) {
        int c0 = this.n1.c0(j);
        if (c0 != -1) {
            if (!this.m1.T2(c0)) {
                su.c(this.k1, c0);
            }
            this.n1.o(c0);
            if (c0 > 0) {
                this.i1.B(c0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f4(xs1 xs1Var) {
        this.n1.O(t0().E(), xs1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g4(View view, w0 w0Var) {
        switch (f.a[w0Var.a.ordinal()]) {
            case 1:
                this.e1.R();
                N2(this.q1, this.n1.a() == 0);
                break;
            case 2:
                P3(view);
                break;
            case 3:
                A4(((Boolean) w0Var.b).booleanValue());
                break;
            case 4:
                L4();
                break;
            case 5:
                s4(((Boolean) w0Var.b).booleanValue());
                break;
            case 6:
                I4(((Integer) w0Var.b).intValue());
                break;
            case 7:
                M2(this.v1);
                break;
            case 8:
                w4(((Boolean) w0Var.b).booleanValue());
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                if (this.n1.a() > 0) {
                    this.e1.R();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h4(String str) {
        if (Objects.equals(str, this.s1.getText().toString())) {
            return;
        }
        this.s1.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i4(pi0 pi0Var) {
        if (pi0Var != null) {
            xy2.h(R1(), this.s1);
        }
        this.j1.z(pi0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j4(List list) {
        this.o1.S(list);
        N2(this.l1, (list == null || list.isEmpty()) ? false : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k4(String str) {
        this.e1.h0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l4(View view) {
        F3();
        this.e1.b0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m4(View view, View view2) {
        G4(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n4(View view) {
        M2(this.w1);
        this.r1.setClickable(false);
        this.e1.j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o4() {
        int u = this.i1.u();
        if (u == -1) {
            u = 0;
        }
        su.c(this.k1, u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p4() {
        this.e1.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q4(boolean z, int i) {
        if (!z) {
            ChatMessagesRecyclerView chatMessagesRecyclerView = this.k1;
            chatMessagesRecyclerView.q1(0, (-chatMessagesRecyclerView.getHeight()) / 3);
        }
        RecyclerView.d0 Z = this.k1.Z(i);
        if (Z instanceof ew.c) {
            o5.r(Z.a, j02.k, j02.l, 800, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r4(lm lmVar) {
        lmVar.B2(M(), lmVar.q0());
    }

    private void s4(boolean z) {
        if (!z) {
            K4(this.M0.J(this.z1));
        } else {
            if (this.T0.a()) {
                return;
            }
            this.R0.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t4(ActivityResult activityResult) {
        if (activityResult.b() != -1 || activityResult.a() == null) {
            return;
        }
        Intent a2 = activityResult.a();
        if (a2.getClipData() == null) {
            if (a2.getData() != null) {
                Uri data = a2.getData();
                this.e1.v(data, oe0.a(Q1(), data));
                return;
            }
            return;
        }
        for (int i = 0; i < a2.getClipData().getItemCount(); i++) {
            Uri uri = a2.getClipData().getItemAt(i).getUri();
            this.e1.v(uri, oe0.a(Q1(), uri));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u4(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Uri uri = (Uri) it.next();
                this.e1.v(uri, oe0.a(Q1(), uri));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v4(pi0 pi0Var) {
        int i;
        RecyclerView.d0 Z;
        View a0;
        long W = this.M0.W(pi0Var.getId());
        if (W == -1 || (Z = this.k1.Z((i = (int) W))) == null || (a0 = this.n1.a0(i)) == null) {
            return;
        }
        J4(pi0Var, Z.a, a0);
    }

    private void w4(boolean z) {
        if (z) {
            this.e1.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x4(int i, int i2) {
        if (i > 0) {
            this.n1.p(i - 1, ew.d.HEADER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y4(int i, int i2) {
        if (this.g1.d()) {
            if (i != 0) {
                long j = this.D1;
                if (j != -1) {
                    E4(j);
                    return;
                } else {
                    if (this.C1 != -1) {
                        F4();
                        return;
                    }
                    return;
                }
            }
            boolean z = true;
            for (int i3 = 0; i3 < i2; i3++) {
                pi0 b0 = this.n1.b0(i3);
                if (b0 != null && !b0.u()) {
                    z = false;
                }
            }
            if (z) {
                su.c(this.k1, 0);
            } else {
                if (this.m1.S2() > 0) {
                    int v = this.i1.v() + i2;
                    this.i1.B(v);
                    int i4 = v - 1;
                    pi0 b02 = this.n1.b0(i4);
                    if (b02 != null) {
                        this.n1.l0(b02.getId());
                        this.n1.o(i4);
                    }
                }
                if (this.m1.S2() < 2 && this.k1.E1()) {
                    su.c(this.k1, 0);
                }
            }
            this.e1.g0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.u, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void V0() {
        ff ffVar;
        this.k1.setAdapter(null);
        v0 v0Var = this.e1;
        if (v0Var != null) {
            J2(v0Var.D(), false);
        }
        if (this.T0.a() && (ffVar = this.h1) != null) {
            ffVar.V(ff.a.HIDDEN);
        }
        I2(null);
        this.Q0.b();
        super.V0();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        xy2.b(H(), s0());
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        x2();
        L3();
        R3(view);
        P3(view);
        S3(view);
        M3();
        N3();
        K3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z4(Map map) {
    }
}
