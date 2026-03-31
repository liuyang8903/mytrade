package net.metaquotes.channels;

import android.content.DialogInterface;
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
import defpackage.a3;
import defpackage.ao0;
import defpackage.b21;
import defpackage.b22;
import defpackage.bv;
import defpackage.c42;
import defpackage.cl0;
import defpackage.co;
import defpackage.cz;
import defpackage.dn;
import defpackage.e21;
import defpackage.ea2;
import defpackage.eq;
import defpackage.f3;
import defpackage.gk1;
import defpackage.h22;
import defpackage.h3;
import defpackage.h81;
import defpackage.h9;
import defpackage.hb2;
import defpackage.i3;
import defpackage.ih0;
import defpackage.jh0;
import defpackage.k3;
import defpackage.kd3;
import defpackage.kv;
import defpackage.l4;
import defpackage.m11;
import defpackage.m3;
import defpackage.ma2;
import defpackage.mz1;
import defpackage.n80;
import defpackage.nh0;
import defpackage.nu;
import defpackage.ob1;
import defpackage.of;
import defpackage.p11;
import defpackage.p5;
import defpackage.pk2;
import defpackage.py1;
import defpackage.qy1;
import defpackage.sc3;
import defpackage.ss1;
import defpackage.t92;
import defpackage.td3;
import defpackage.tg0;
import defpackage.ul;
import defpackage.vw;
import defpackage.vz;
import defpackage.ww;
import defpackage.x02;
import defpackage.xe;
import defpackage.y30;
import defpackage.za2;
import defpackage.ze;
import defpackage.zh1;
import defpackage.zx1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.metaquotes.channels.ChatMessagesFragment;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.paging.ChatMessagesRecyclerView;
import net.metaquotes.channels.v0;
import net.metaquotes.channels.w0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatMessagesFragment extends t1 {
    m11 L0;
    e2 M0;
    vz N0;
    td3 O0;
    NotificationsBase P0;
    kd3 Q0;
    ss1 R0;
    l4 S0;
    pk2 T0;
    b22 U0;
    ih0 V0;
    jh0 W0;
    DownloadDispatcher X0;
    mz1 Y0;
    h81 Z0;
    y30 a1;
    private v0 e1;
    private gk1 f1;
    private vw g1;
    private of h1;
    private xe i1;
    private ze j1;
    private ChatMessagesRecyclerView k1;
    private RecyclerView l1;
    private ChatMessagesLayoutManager m1;
    private ww n1;
    private nh0 o1;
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
    private final m3 b1 = F(new f3(5), new a3() { // from class: qv
        @Override // defpackage.a3
        public final void a(Object obj) {
            ChatMessagesFragment.this.v4((List) obj);
        }
    });
    private final m3 c1 = F(new k3(), new a3() { // from class: rv
        @Override // defpackage.a3
        public final void a(Object obj) {
            ChatMessagesFragment.this.u4((ActivityResult) obj);
        }
    });
    private final m3 d1 = F(new i3(), new a3() { // from class: sv
        @Override // defpackage.a3
        public final void a(Object obj) {
            ChatMessagesFragment.this.A4((Map) obj);
        }
    });
    private long A1 = -1;
    private long B1 = -1;
    private long C1 = -1;
    private long D1 = -1;
    private final Runnable E1 = new a();
    private final Runnable F1 = new b();
    private final ao0 G1 = new ao0(this);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatMessagesFragment chatMessagesFragment = ChatMessagesFragment.this;
            chatMessagesFragment.O2(chatMessagesFragment.v1);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p5.j(ChatMessagesFragment.this.u1, 150);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends RecyclerView.j {
        c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i, int i2) {
            ChatMessagesFragment.this.z4(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i, int i2) {
            ChatMessagesFragment.this.y4(i, i2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e implements qy1 {
        e() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(n80 n80Var) {
            cl0 b0;
            if (n80Var instanceof bv) {
                int c0 = ChatMessagesFragment.this.n1.c0(((bv) n80Var).g());
                if (c0 == -1 || (b0 = ChatMessagesFragment.this.n1.b0(c0)) == null) {
                    return;
                }
                if (n80Var.c() == ma2.b0) {
                    ChatMessagesFragment.this.e1.b0(b0);
                } else if (n80Var.c() == ma2.R) {
                    ChatMessagesFragment.this.I4(b0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    private void B4(boolean z) {
        M2(z ? hb2.b0 : hb2.a0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C4() {
        if (!this.L0.d()) {
            this.R0.d(this.T0.a() ? ma2.t0 : ma2.s0, ma2.a0, new ul(this.z1).a());
        } else {
            eq eqVar = new eq();
            eqVar.I3(this.z1);
            eqVar.A2(M(), eqVar.q0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D4(cl0 cl0Var) {
        this.i1.z(this.n1.c0(cl0Var.getId()));
        F4(cl0Var.j().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E4(int i) {
        if (i == hb2.N0) {
            androidx.lifecycle.q e2 = this.G1.e(R1());
            ob1 t0 = t0();
            final v0 v0Var = this.e1;
            Objects.requireNonNull(v0Var);
            e2.j(t0, new zx1() { // from class: lw
                @Override // defpackage.zx1
                public final void d(Object obj) {
                    v0.this.p((Uri) obj);
                }
            });
            return;
        }
        if (i != hb2.P0) {
            this.c1.a(nu.f("*/*"));
        } else if (h3.a.e()) {
            this.b1.a(new h22.a().b(h3.c.a).a());
        } else {
            this.c1.a(nu.f("image/*"));
        }
    }

    private void F4(long j) {
        final int c0 = this.n1.c0(j);
        if (c0 == -1) {
            this.u1.setAlpha(1.0f);
            this.D1 = j;
            this.n1.h0();
        } else {
            p5.g(this.u1);
            final boolean U2 = this.m1.U2(c0);
            if (!U2) {
                this.m1.D1(c0);
            }
            this.k1.post(new Runnable() { // from class: jw
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.r4(U2, c0);
                }
            });
            this.D1 = -1L;
        }
    }

    private void G4() {
        long j = this.C1;
        if (j != -1) {
            int c0 = this.n1.c0(j);
            if (c0 == -1) {
                this.u1.setAlpha(1.0f);
                this.n1.h0();
                return;
            }
            p5.g(this.u1);
            ChatMessagesLayoutManager chatMessagesLayoutManager = this.m1;
            if (c0 < this.n1.a()) {
                c0++;
            }
            chatMessagesLayoutManager.G2(c0, this.k1.getHeight());
            this.C1 = -1L;
        }
    }

    private void H3() {
        if (TextUtils.isEmpty(this.s1.getText())) {
            return;
        }
        final String obj = this.s1.getText().toString();
        this.s1.post(new Runnable() { // from class: uv
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessagesFragment.this.V3(obj);
            }
        });
    }

    private void H4(View view) {
        final dn Z2 = new dn().Z2(new e21() { // from class: ew
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.E4(((Integer) obj).intValue());
            }
        });
        if (!sc3.d(view)) {
            Z2.A2(M(), Z2.q0());
        } else {
            sc3.b(Q1(), view);
            view.postDelayed(new Runnable() { // from class: fw
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.s4(Z2);
                }
            }, 250L);
        }
    }

    private void I3() {
        new androidx.recyclerview.widget.i(new cz(N(), new cz.a() { // from class: lv
            @Override // cz.a
            public final void a(int i) {
                ChatMessagesFragment.this.W3(i);
            }
        })).m(this.k1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I4(cl0 cl0Var) {
        co j3 = new co().j3(cl0Var);
        j3.A2(M(), j3.q0());
    }

    private void J3() {
        long j = this.B1;
        if (j != -1) {
            this.e1.u(j);
        }
        this.B1 = -1L;
    }

    private void J4(int i) {
        M2(i == -11 ? hb2.y0 : hb2.x0);
    }

    private void K3() {
        long j = this.A1;
        if (j != -1) {
            this.C1 = j;
            G4();
            this.A1 = -1L;
        }
    }

    private void K4(cl0 cl0Var, View view, View view2) {
        c42 c42Var = new c42(H(), this.f1);
        c42Var.u(new e());
        c42Var.v(view, view2);
        this.f1.l(cl0Var.getId(), this.z1);
    }

    private void L3() {
        String str = this.y1;
        if (str != null) {
            this.e1.W(str);
        } else {
            Uri uri = this.x1;
            if (uri != null) {
                this.e1.V(uri);
            }
        }
        this.y1 = null;
        this.x1 = null;
    }

    private void L4(Object obj) {
        String str = obj instanceof ChatDialog ? ((ChatDialog) obj).name : "??";
        zh1 zh1Var = new zh1(Q1());
        zh1Var.G(p0(hb2.E, str));
        zh1Var.M(hb2.A1, new DialogInterface.OnClickListener() { // from class: tv
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        zh1Var.w();
    }

    private void M3() {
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

    private void M4() {
        v2(this.w1);
        P2(this.p1, this.e1.q());
        P2(this.r1, this.e1.M());
        this.r1.setClickable(true);
    }

    private void N3() {
        Bundle L = L();
        if (L != null) {
            this.z1 = L.getLong("chat_id");
            this.B1 = L.getLong("forward_message_id", -1L);
            this.A1 = L.getLong("scroll_to_message_id", -1L);
            this.y1 = L.getString("share_text");
            this.x1 = (Uri) L.getParcelable("share_file_uri");
        }
    }

    private void O3() {
        if (this.e1.q()) {
            I3();
        }
    }

    private void P3() {
        ChatMessagesRecyclerView chatMessagesRecyclerView = (ChatMessagesRecyclerView) t2(ma2.j3);
        this.k1 = chatMessagesRecyclerView;
        ChatMessagesLayoutManager chatMessagesLayoutManager = new ChatMessagesLayoutManager(chatMessagesRecyclerView.getContext());
        this.m1 = chatMessagesLayoutManager;
        this.k1.setLayoutManager(chatMessagesLayoutManager);
        this.n1 = new ww(this.z1, this.M0, this.Q0, this.X0, this.V0, this.W0).m0(new e21() { // from class: vv
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.b4((String) obj);
            }
        }).k0(new e21() { // from class: xv
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.D4((cl0) obj);
            }
        }).i0(new e21() { // from class: yv
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.c4((MessageAttachment) obj);
            }
        }).j0(new e21() { // from class: zv
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.w4((cl0) obj);
            }
        });
        vw j = new vw().n(new e21() { // from class: aw
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.d4((Boolean) obj);
            }
        }).k(new p11() { // from class: bw
            @Override // defpackage.p11
            public final void a() {
                ChatMessagesFragment.this.X3();
            }
        }).j(new e21() { // from class: cw
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.Z3((Boolean) obj);
            }
        });
        this.g1 = j;
        this.n1.K(j);
        this.k1.setAdapter(this.n1);
        this.n1.E(new c());
        this.k1.postDelayed(this.E1, 200L);
        this.l1 = (RecyclerView) t2(ma2.k3);
        nh0 Z = new nh0().Z(new e21() { // from class: dw
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatMessagesFragment.this.a4((h9) obj);
            }
        });
        this.o1 = Z;
        this.l1.setAdapter(Z);
        this.k1.l(new d());
    }

    private void Q3(View view) {
        String y = this.e1.y();
        String x = this.e1.x(R1());
        if (this.L0.d()) {
            this.h1 = new of(Q1(), R1(), view, this.T0.a() ? ma2.j4 : ma2.i4).K(this.e1.F(R1())).Y(y).Z(this.e1.L() ? Integer.valueOf(ea2.S) : null).W(x).Q(new p11() { // from class: wv
                @Override // defpackage.p11
                public final void a() {
                    ChatMessagesFragment.this.e4();
                }
            }).L(new p11() { // from class: hw
                @Override // defpackage.p11
                public final void a() {
                    ChatMessagesFragment.this.C4();
                }
            });
            if (this.T0.a()) {
                this.h1.y();
                return;
            }
            return;
        }
        L2(this.e1.w(), true);
        if (TextUtils.isEmpty(y)) {
            H2(hb2.G1);
        } else {
            I2(y);
            G2(x);
        }
        J2(this.e1.L() ? Integer.valueOf(ea2.S) : null);
        if (this.T0.a()) {
            A2(true);
        }
    }

    private void R3() {
        final long z = this.e1.z();
        if (z != -1) {
            this.n1.l0(z);
            this.k1.post(new Runnable() { // from class: iw
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.f4(z);
                }
            });
        }
        this.e1.Z();
    }

    private void S3(final View view) {
        v0 v0Var = (v0) new androidx.lifecycle.f0(this).b(v0.class);
        this.e1 = v0Var;
        v0Var.Y(this.z1);
        this.e1.C().j(t0(), new zx1() { // from class: mw
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatMessagesFragment.this.g4((x02) obj);
            }
        });
        this.e1.G().j(t0(), new zx1() { // from class: nw
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatMessagesFragment.this.h4(view, (w0) obj);
            }
        });
        this.e1.B().j(t0(), new zx1() { // from class: ow
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatMessagesFragment.this.i4((String) obj);
            }
        });
        this.e1.E().j(t0(), new zx1() { // from class: pw
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatMessagesFragment.this.j4((cl0) obj);
            }
        });
        this.e1.v().j(t0(), new zx1() { // from class: qw
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatMessagesFragment.this.k4((List) obj);
            }
        });
        this.f1 = (gk1) new androidx.lifecycle.f0(this).b(gk1.class);
    }

    private void T3(final View view) {
        EditText editText = (EditText) t2(ma2.s2);
        this.s1 = editText;
        editText.addTextChangedListener(new b21() { // from class: rw
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                a21.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.b21
            public final void q(String str) {
                ChatMessagesFragment.this.l4(str);
            }
        });
        ImageButton imageButton = (ImageButton) t2(ma2.J);
        this.t1 = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: sw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatMessagesFragment.this.m4(view2);
            }
        });
        ((ImageButton) t2(ma2.x)).setOnClickListener(new View.OnClickListener() { // from class: mv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatMessagesFragment.this.n4(view, view2);
            }
        });
        this.v1 = t2(ma2.W1);
        this.u1 = (LinearProgressIndicator) t2(ma2.s);
        this.p1 = (LinearLayout) t2(ma2.t2);
        this.q1 = (LinearLayout) t2(ma2.Z0);
        this.w1 = t2(ma2.N3);
        RelativeLayout relativeLayout = (RelativeLayout) t2(ma2.M3);
        this.r1 = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: nv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatMessagesFragment.this.o4(view2);
            }
        });
        M4();
        this.i1 = new xe(R1(), view).A(new p11() { // from class: ov
            @Override // defpackage.p11
            public final void a() {
                ChatMessagesFragment.this.p4();
            }
        });
        this.j1 = new ze(R1(), view, this.M0).w(new p11() { // from class: pv
            @Override // defpackage.p11
            public final void a() {
                ChatMessagesFragment.this.q4();
            }
        });
        P3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U3() {
        this.t1.setClickable(true);
        this.s1.setAlpha(0.0f);
        p5.i(this.s1);
        this.s1.setHint(hb2.T1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V3(String str) {
        this.t1.setClickable(false);
        this.s1.setHint(str);
        EditText editText = this.s1;
        p5.F(editText, -editText.getHeight(), 200, true, new p11() { // from class: kw
            @Override // defpackage.p11
            public final void a() {
                ChatMessagesFragment.this.U3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W3(int i) {
        this.e1.b0(this.n1.b0(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3() {
        K3();
        J3();
        L3();
        R3();
        this.k1.removeCallbacks(this.E1);
        v2(this.v1);
        P2(this.q1, this.n1.a() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y3() {
        if (this.n1.a() > 0) {
            this.k1.removeCallbacks(this.E1);
            v2(this.v1);
            P2(this.q1, this.n1.a() == 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3(Boolean bool) {
        if (bool.booleanValue()) {
            this.k1.post(new Runnable() { // from class: gw
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessagesFragment.this.Y3();
                }
            });
            return;
        }
        this.k1.removeCallbacks(this.E1);
        v2(this.v1);
        P2(this.q1, this.n1.a() == 0);
        this.e1.Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a4(h9 h9Var) {
        this.e1.s(h9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4(String str) {
        this.O0.a(R1(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c4(MessageAttachment messageAttachment) {
        this.Y0.a(this.V0.b(messageAttachment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d4(Boolean bool) {
        if (bool.booleanValue()) {
            this.u1.postDelayed(this.F1, 100L);
        } else {
            this.u1.removeCallbacks(this.F1);
            p5.h(this.u1, 200);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e4() {
        this.R0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f4(long j) {
        int c0 = this.n1.c0(j);
        if (c0 != -1) {
            if (!this.m1.T2(c0)) {
                kv.c(this.k1, c0);
            }
            this.n1.o(c0);
            if (c0 > 0) {
                this.i1.B(c0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g4(x02 x02Var) {
        this.n1.O(t0().G(), x02Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h4(View view, w0 w0Var) {
        switch (f.a[w0Var.a.ordinal()]) {
            case 1:
                this.e1.K();
                P2(this.q1, this.n1.a() == 0);
                break;
            case 2:
                Q3(view);
                break;
            case 3:
                B4(((Boolean) w0Var.b).booleanValue());
                break;
            case 4:
                M4();
                break;
            case 5:
                t4(((Boolean) w0Var.b).booleanValue());
                break;
            case 6:
                J4(((Integer) w0Var.b).intValue());
                break;
            case 7:
                O2(this.v1);
                break;
            case 8:
                x4(((Boolean) w0Var.b).booleanValue());
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                if (this.n1.a() > 0) {
                    this.e1.K();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i4(String str) {
        if (Objects.equals(str, this.s1.getText().toString())) {
            return;
        }
        this.s1.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j4(cl0 cl0Var) {
        if (cl0Var != null) {
            sc3.h(R1(), this.s1);
        }
        this.j1.z(cl0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k4(List list) {
        this.o1.S(list);
        P2(this.l1, (list == null || list.isEmpty()) ? false : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l4(String str) {
        this.e1.a0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m4(View view) {
        H3();
        this.e1.U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n4(View view, View view2) {
        H4(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o4(View view) {
        O2(this.w1);
        this.r1.setClickable(false);
        this.e1.d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p4() {
        int u = this.i1.u();
        if (u == -1) {
            u = 0;
        }
        kv.c(this.k1, u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q4() {
        this.e1.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r4(boolean z, int i) {
        if (!z) {
            ChatMessagesRecyclerView chatMessagesRecyclerView = this.k1;
            chatMessagesRecyclerView.q1(0, (-chatMessagesRecyclerView.getHeight()) / 3);
        }
        RecyclerView.d0 Z = this.k1.Z(i);
        if (Z instanceof ww.c) {
            p5.r(Z.a, t92.k, t92.l, 800, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s4(dn dnVar) {
        dnVar.A2(M(), dnVar.q0());
    }

    private void t4(boolean z) {
        if (!z) {
            L4(this.M0.J(this.z1));
        } else {
            if (this.T0.a()) {
                return;
            }
            this.R0.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u4(ActivityResult activityResult) {
        if (activityResult.b() != -1 || activityResult.a() == null) {
            return;
        }
        Intent a2 = activityResult.a();
        if (a2.getClipData() == null) {
            if (a2.getData() != null) {
                Uri data = a2.getData();
                this.e1.o(data, tg0.a(Q1(), data));
                return;
            }
            return;
        }
        for (int i = 0; i < a2.getClipData().getItemCount(); i++) {
            Uri uri = a2.getClipData().getItemAt(i).getUri();
            this.e1.o(uri, tg0.a(Q1(), uri));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v4(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Uri uri = (Uri) it.next();
                this.e1.o(uri, tg0.a(Q1(), uri));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w4(cl0 cl0Var) {
        int i;
        RecyclerView.d0 Z;
        View a0;
        long W = this.M0.W(cl0Var.getId());
        if (W == -1 || (Z = this.k1.Z((i = (int) W))) == null || (a0 = this.n1.a0(i)) == null) {
            return;
        }
        K4(cl0Var, Z.a, a0);
    }

    private void x4(boolean z) {
        if (z) {
            this.e1.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y4(int i, int i2) {
        if (i > 0) {
            this.n1.p(i - 1, ww.d.HEADER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z4(int i, int i2) {
        if (this.g1.c()) {
            if (i != 0) {
                long j = this.D1;
                if (j != -1) {
                    F4(j);
                    return;
                } else {
                    if (this.C1 != -1) {
                        G4();
                        return;
                    }
                    return;
                }
            }
            boolean z = true;
            for (int i3 = 0; i3 < i2; i3++) {
                cl0 b0 = this.n1.b0(i3);
                if (b0 != null && !b0.u()) {
                    z = false;
                }
            }
            if (z) {
                kv.c(this.k1, 0);
            } else {
                if (this.m1.S2() > 0) {
                    int v = this.i1.v() + i2;
                    this.i1.B(v);
                    int i4 = v - 1;
                    cl0 b02 = this.n1.b0(i4);
                    if (b02 != null) {
                        this.n1.l0(b02.getId());
                        this.n1.o(i4);
                    }
                }
                if (this.m1.S2() < 2 && this.k1.D1()) {
                    kv.c(this.k1, 0);
                }
            }
            this.e1.Z();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.u, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void V0() {
        of ofVar;
        this.k1.setAdapter(null);
        v0 v0Var = this.e1;
        if (v0Var != null) {
            L2(v0Var.w(), false);
        }
        if (this.T0.a() && (ofVar = this.h1) != null) {
            ofVar.V(of.a.HIDDEN);
        }
        J2(null);
        this.Q0.b();
        super.V0();
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        this.e1.c0();
        this.e1.n0();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        sc3.b(H(), s0());
        this.e1.e0();
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        N3();
        S3(view);
        Q3(view);
        T3(view);
        O3();
        M3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A4(Map map) {
    }
}
