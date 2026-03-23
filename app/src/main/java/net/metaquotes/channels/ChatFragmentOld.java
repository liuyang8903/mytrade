package net.metaquotes.channels;

import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c12;
import defpackage.c21;
import defpackage.cf0;
import defpackage.dx;
import defpackage.dx0;
import defpackage.gm1;
import defpackage.hf0;
import defpackage.i70;
import defpackage.iu;
import defpackage.jd0;
import defpackage.ju;
import defpackage.k9;
import defpackage.ky;
import defpackage.lr1;
import defpackage.mr1;
import defpackage.n31;
import defpackage.nz1;
import defpackage.oe0;
import defpackage.oq1;
import defpackage.pq1;
import defpackage.pr1;
import defpackage.pz2;
import defpackage.re;
import defpackage.rv1;
import defpackage.sx0;
import defpackage.t92;
import defpackage.tt1;
import defpackage.tv1;
import defpackage.ty1;
import defpackage.vt;
import defpackage.x12;
import defpackage.xy2;
import defpackage.yp1;
import defpackage.yz2;
import java.io.File;
import java.util.List;
import java.util.Objects;
import net.metaquotes.channels.ChatFragmentOld;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatFragmentOld extends p1 implements View.OnClickListener, TextView.OnEditorActionListener, ViewTreeObserver.OnGlobalLayoutListener {
    public static final int W1 = c12.h0 + 1;
    public static final int X1 = c12.g0 + 1;
    tt1 A1;
    mr1 B1;
    d2 C1;
    cf0 D1;
    lr1 E1;
    pz2 F1;
    DownloadDispatcher G1;
    n31 H1;
    t92 I1;
    gm1 J1;
    nz1 K1;
    pr1 L1;
    yz2 M1;
    tv1 N1;
    private long j1;
    private View k1;
    private View l1;
    private View m1;
    private View n1;
    private View o1;
    private EditText p1;
    private q0 q1;
    private re r1;
    private int t1;
    private String v1;
    private RecyclerView x1;
    private Integer y1;
    private Integer z1;
    private boolean s1 = false;
    private int u1 = 0;
    private File w1 = null;
    private final hf0 O1 = new hf0().Z(new sx0() { // from class: bt
        @Override // defpackage.sx0
        public final void a(Object obj) {
            ChatFragmentOld.this.X3((k9) obj);
        }
    });
    private final ty1 P1 = new a();
    private final ty1 Q1 = new b();
    private Runnable R1 = new c();
    private final ty1 S1 = new d();
    private final ty1 T1 = new e();
    private final ty1 U1 = new f();
    private final pq1 V1 = new g();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ty1 {
        a() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
            RecyclerView recyclerView = chatFragmentOld.Q0;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(chatFragmentOld.R1);
            }
            ChatFragmentOld.this.j3().c();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements ty1 {
        b() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            ChatFragmentOld.this.h4();
            ChatFragmentOld.this.j3().b();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatFragmentOld.this.j3().c();
            ChatFragmentOld.this.j3().d();
            ChatFragmentOld.this.v3();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements ty1 {
        d() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
            chatFragmentOld.u3(6, i2 != 0, chatFragmentOld.j1);
            if (i2 != 0 || i == 0) {
                return;
            }
            ChatFragmentOld.this.l3(1);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements ty1 {
        e() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            if (ChatFragmentOld.this.H() == null) {
                return;
            }
            if (i == 3 || i == 4 || i == 5) {
                ChatFragmentOld.this.T3();
                ChatFragmentOld.this.U3();
                ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
                chatFragmentOld.u3(i, i2 != 0, chatFragmentOld.j1);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f implements ty1 {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Object obj) {
            try {
                ChatFragmentOld.this.B1.a((File) obj);
            } catch (Throwable unused) {
                ChatFragmentOld.this.H1.a("Chat", "unable to show file content");
            }
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, final Object obj) {
            FragmentActivity H = ChatFragmentOld.this.H();
            if (H == null) {
                return;
            }
            ChatFragmentOld.this.T3();
            if (i == 5 && ChatFragmentOld.this.t1 != ChatFragmentOld.this.q1.a()) {
                ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
                chatFragmentOld.t1 = chatFragmentOld.q1.a();
                ChatFragmentOld.this.U3();
            }
            if (i == 0) {
                ChatFragmentOld.this.g4();
                ChatFragmentOld.this.e4();
                new c21().a(ChatFragmentOld.this.H(), ChatFragmentOld.this);
            }
            if (i == 1 && (obj instanceof Long) && ((Long) obj).longValue() == ChatFragmentOld.this.j1) {
                ChatFragmentOld.this.g4();
                ChatFragmentOld.this.e4();
                new c21().a(ChatFragmentOld.this.H(), ChatFragmentOld.this);
                if (ChatFragmentOld.this.q1 != null) {
                    ChatFragmentOld.this.q1.d();
                    ChatFragmentOld.this.v3();
                }
            }
            if (i == 17) {
                if (i2 < 0) {
                    if (i2 == -11) {
                        Toast.makeText(H, x12.y0, 1).show();
                        return;
                    } else {
                        Toast.makeText(H, x12.x0, 1).show();
                        return;
                    }
                }
                if ((obj instanceof File) && i2 == 0) {
                    H.runOnUiThread(new Runnable() { // from class: net.metaquotes.channels.j0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ChatFragmentOld.f.this.c(obj);
                        }
                    });
                    return;
                }
                return;
            }
            if (i == 6) {
                if (i2 == -9) {
                    Resources resources = H.getResources();
                    ChatFragmentOld chatFragmentOld2 = ChatFragmentOld.this;
                    ChatDialog J = chatFragmentOld2.C1.J(chatFragmentOld2.j1);
                    if (J == null || J.type != 1) {
                        return;
                    }
                    Toast.makeText(H, resources.getString(x12.j, J.name), 1).show();
                    return;
                }
                return;
            }
            if (i == -2) {
                if (i2 == -2) {
                    Toast.makeText(H, H.getResources().getString(x12.s0), 1).show();
                    return;
                }
                return;
            }
            if (i == 16) {
                if (i2 == -9) {
                    Toast.makeText(H, x12.S, 1).show();
                }
            } else {
                if (i != 14 || i2 <= 0 || obj == null) {
                    if (i == 23) {
                        Toast.makeText(H, (i2 == 0 || (obj instanceof Long ? ((Long) obj).longValue() : 0L) == 0) ? x12.a0 : x12.b0, 1).show();
                        ChatFragmentOld.this.e4();
                        return;
                    }
                    return;
                }
                if (((ChatDialog) obj).id != ChatFragmentOld.this.j1 || ChatFragmentOld.this.I1.a()) {
                    return;
                }
                ChatFragmentOld.this.J1.e();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g implements pq1 {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(ChatMessage chatMessage, View view, View view2) {
            ChatFragmentOld.this.f4(chatMessage, view, view2);
        }

        @Override // defpackage.pq1
        public /* synthetic */ void b(Object obj) {
            oq1.a(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void a(final ChatMessage chatMessage) {
            int i;
            RecyclerView.d0 Z;
            int i2;
            long W = ChatFragmentOld.this.C1.W(chatMessage.id);
            if (W == -1 || (Z = ChatFragmentOld.this.Q0.Z((i = (int) W))) == null) {
                return;
            }
            final View P = ChatFragmentOld.this.q1.P(i);
            final View view = Z.a;
            if (xy2.d(ChatFragmentOld.this.s0())) {
                xy2.b(ChatFragmentOld.this.H(), ChatFragmentOld.this.s0());
                i2 = 50;
            } else {
                i2 = 0;
            }
            if (P != null) {
                view.postDelayed(new Runnable() { // from class: net.metaquotes.channels.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatFragmentOld.g.this.d(chatMessage, view, P);
                    }
                }, i2);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class h implements pq1 {
        h() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(i70 i70Var) {
            ChatMessage chatMessage;
            if (i70Var instanceof ju) {
                chatMessage = ChatFragmentOld.this.C1.k0(((ju) i70Var).g());
            } else {
                chatMessage = null;
            }
            if (chatMessage == null || i70Var.c() != c12.e0) {
                return;
            }
            ChatFragmentOld.this.X0.z(chatMessage);
        }
    }

    private void P3() {
        new androidx.recyclerview.widget.i(new ky(N(), new ky.a() { // from class: jt
            @Override // ky.a
            public final void a(int i) {
                ChatFragmentOld.this.V3(i);
            }
        })).m(this.Q0);
        this.Q0.setItemAnimator(null);
    }

    private NotificationManager Q3() {
        Context N = N();
        if (N != null) {
            return (NotificationManager) N.getSystemService("notification");
        }
        return null;
    }

    private int R3(View view) {
        return view.getParent() == view.getRootView() ? view.getTop() : view.getTop() + R3((View) view.getParent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T3() {
        if (!this.s1 || this.u1 == Integer.MAX_VALUE) {
            ChatDialog J = this.C1.J(this.j1);
            this.u1 = this.C1.C0(this.j1);
            this.s1 = this.C1.I0(J);
            this.q1.d();
            v3();
            if (!TextUtils.isEmpty(this.v1)) {
                this.u1 = -1;
                this.q1.O();
                this.C1.V0(J, this.v1, null, null);
            } else if (J != null) {
                if (this.u1 == this.q1.a() || this.u1 < 0) {
                    this.q1.O();
                } else {
                    this.q1.Z(J.lastAccess);
                }
            }
            this.C1.H0(J);
            this.C1.K(J);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U3() {
        RecyclerView recyclerView = this.Q0;
        if (recyclerView == null) {
            return;
        }
        int i = this.u1;
        if (i == Integer.MAX_VALUE) {
            recyclerView.m1(this.q1.a() - 1);
        } else if (i < 0) {
            recyclerView.m1(this.q1.a() - 1);
        } else {
            recyclerView.m1(i);
            this.Q0.post(new Runnable() { // from class: ht
                @Override // java.lang.Runnable
                public final void run() {
                    ChatFragmentOld.this.W3();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V3(int i) {
        Object S = this.q1.S(i, false);
        if (S instanceof ChatMessage) {
            this.X0.z((ChatMessage) S);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W3() {
        int a2 = (this.q1.a() - i3(this.Q0)) - 1;
        this.W0 = a2;
        q3(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3(k9 k9Var) {
        this.X0.p(k9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y3(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            this.w1 = vt.d(this, X1);
        } else if (i == 1) {
            vt.c(this, W1);
        } else {
            if (i != 2) {
                return;
            }
            vt.a(this, W1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3(View view, boolean z) {
        if (z) {
            return;
        }
        S3(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a4() {
        this.X0.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4(ChatMessage chatMessage) {
        if (chatMessage != null) {
            xy2.h(H(), this.p1);
        }
    }

    private void d4(int i) {
        Object S = this.q1.S(i, false);
        if (S instanceof ChatMessage) {
            for (MessageAttachment messageAttachment : ((ChatMessage) S).getAttachments()) {
                if (messageAttachment.isImage()) {
                    this.F1.f(messageAttachment);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e4() {
        ChatDialog J = this.C1.J(this.j1);
        if (this.o1 != null) {
            if (dx.a(J)) {
                this.o1.setVisibility(0);
                this.l1.setVisibility(8);
                return;
            }
            this.o1.setVisibility(8);
            if (J != null && J.isHidden() && J.type == 3) {
                this.l1.setVisibility(0);
            } else {
                this.l1.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f4(ChatMessage chatMessage, View view, View view2) {
        rv1 rv1Var = new rv1(H(), this.Y0);
        rv1Var.u(new h());
        rv1Var.v(view, view2);
        this.Y0.s(chatMessage.id, this.j1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g4() {
        ChatDialog J = this.C1.J(this.j1);
        String a2 = jd0.a(J);
        if (J == null || TextUtils.isEmpty(a2)) {
            G2(x12.G1);
        } else {
            H2(a2);
            F2(jd0.f(this.C1, J, N()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h4() {
        RecyclerView recyclerView = this.Q0;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(this.R1);
            this.Q0.postDelayed(this.R1, 2000L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void J0(int i, int i2, Intent intent) {
        String c2;
        super.J0(i, i2, intent);
        FragmentActivity H = H();
        if (i2 != -1) {
            return;
        }
        String str = null;
        if (i == X1) {
            File file = this.w1;
            if (file == null) {
                this.H1.a("Chat", "take photo internal error");
            } else {
                this.X0.m(new k9(Uri.fromFile(file).toString(), null));
            }
        }
        if (i != W1 || intent == null || H == null) {
            return;
        }
        Uri data = intent.getData();
        oe0 a2 = oe0.a(H(), data);
        if (a2 != null && ((c2 = a2.c()) == null || !c2.contains("image"))) {
            str = a2.b();
        }
        this.X0.m(new k9(data.toString(), str));
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        Bundle L = L();
        if (L != null) {
            this.j1 = L.getLong("chat_id");
            this.v1 = L.getString("chat_send");
        }
        androidx.lifecycle.q q = this.X0.q();
        final hf0 hf0Var = this.O1;
        Objects.requireNonNull(hf0Var);
        q.j(this, new yp1() { // from class: dt
            @Override // defpackage.yp1
            public final void d(Object obj) {
                hf0.this.S((List) obj);
            }
        });
    }

    protected void S3(View view) {
        FragmentActivity H = H();
        if (H == null) {
            return;
        }
        ((InputMethodManager) H.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public void c4() {
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        if (resources == null) {
            return;
        }
        r rVar = new r(H, this.I1);
        CharSequence[] charSequenceArr = {resources.getString(x12.N0), resources.getString(x12.P0), resources.getString(x12.O0)};
        rVar.m(resources.getString(x12.h));
        rVar.j(charSequenceArr, new DialogInterface.OnClickListener() { // from class: ct
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatFragmentOld.this.Y3(dialogInterface, i);
            }
        });
        S3(s0());
        this.N1.c(rVar);
        this.q1.O();
    }

    @Override // net.metaquotes.channels.l
    protected iu j3() {
        return this.q1;
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        ChatDialog J = this.C1.J(this.j1);
        J2(J, true);
        RecyclerView recyclerView = this.Q0;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.q1);
        }
        H();
        nz1.f(J == null ? 0L : J.id);
        this.C1.d1(J != null ? J.id : 0L);
        Publisher.subscribe(1020, this.U1);
        Publisher.subscribe(1008, this.S1);
        Publisher.subscribe(1020, this.T1);
        Publisher.subscribe(1040, this.Q1);
        Publisher.subscribe(1039, this.P1);
        g4();
        e4();
        this.K1.q(H());
        u3(4, false, this.j1);
        if (J != null) {
            T3();
            NotificationManager Q3 = Q3();
            if (Q3 != null) {
                Q3.cancel(String.valueOf(J.id), 0);
            }
            View s0 = s0();
            if (s0 != null) {
                s0.getViewTreeObserver().addOnGlobalLayoutListener(this);
            }
            U3();
        }
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        ChatDialog J = this.C1.J(this.j1);
        J2(J, false);
        this.C1.K(J);
        this.C1.d1(0L);
        nz1.u();
        Publisher.unsubscribe(1020, this.U1);
        Publisher.unsubscribe(1008, this.S1);
        Publisher.unsubscribe(1020, this.T1);
        Publisher.unsubscribe(1040, this.P1);
        Publisher.unsubscribe(1039, this.P1);
        View s0 = s0();
        if (s0 != null) {
            s0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        RecyclerView recyclerView = this.Q0;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
    }

    @Override // net.metaquotes.channels.l
    protected void m3() {
        if (this.s1) {
            this.C1.I0(this.C1.J(this.j1));
        }
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        ChatDialog J = this.C1.J(this.j1);
        this.q1 = new q0(J, null, H(), this.A1, this.V1, this.C1, this.D1, this.E1, this.F1, this.G1, this.L1, this.M1);
        this.o1 = view.findViewById(c12.r);
        EditText editText = (EditText) view.findViewById(c12.z2);
        this.p1 = editText;
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: et
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    ChatFragmentOld.this.Z3(view2, z);
                }
            });
            this.p1.setOnEditorActionListener(this);
            this.p1.setFilters(new InputFilter[]{new InputFilter.LengthFilter(5120)});
        }
        this.k1 = view.findViewById(c12.J3);
        this.l1 = view.findViewById(c12.N);
        View findViewById = view.findViewById(c12.j);
        this.n1 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View view2 = this.l1;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        this.m1 = view.findViewById(c12.u);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(c12.k);
        this.x1 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.O1);
        }
        this.r1 = new re(N(), view, this.C1).w(new dx0() { // from class: ft
            @Override // defpackage.dx0
            public final void a() {
                ChatFragmentOld.this.a4();
            }
        });
        this.X0.q.j(t0(), new yp1() { // from class: gt
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatFragmentOld.this.b4((ChatMessage) obj);
            }
        });
        if (dx.a(J)) {
            P3();
        }
    }

    @Override // net.metaquotes.channels.l
    protected void n3() {
        if (this.s1) {
            this.C1.H0(this.C1.J(this.j1));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == c12.j) {
            c4();
        } else if (id == c12.N) {
            this.C1.i1(this.C1.J(this.j1));
            this.q1.O();
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        this.X0.w();
        S3(textView);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.I1.a()) {
            FragmentActivity H = H();
            View s0 = s0();
            if (H == null || this.m1 == null || s0 == null) {
                return;
            }
            Rect rect = new Rect();
            s0.getWindowVisibleDisplayFrame(rect);
            int R3 = (R3(this.o1) + this.o1.getHeight()) - rect.bottom;
            if (R3 != 0) {
                ViewGroup.LayoutParams layoutParams = this.m1.getLayoutParams();
                int i = layoutParams.height + R3;
                layoutParams.height = i;
                if (i < 0) {
                    layoutParams.height = 0;
                }
                this.m1.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // net.metaquotes.channels.l
    protected void p3(int i, int i2) {
        Integer num = this.y1;
        if (num != null && this.z1 != null) {
            if (i > num.intValue()) {
                for (int intValue = this.y1.intValue(); intValue < i; intValue++) {
                    d4(intValue);
                }
            }
            if (this.z1.intValue() > i2) {
                for (int intValue2 = this.z1.intValue(); intValue2 > i2; intValue2--) {
                    d4(intValue2);
                }
            }
        }
        this.y1 = Integer.valueOf(i);
        this.z1 = Integer.valueOf(i2);
    }

    @Override // net.metaquotes.channels.l
    protected void s3() {
        super.s3();
        View view = this.k1;
        if (view != null) {
            view.setEnabled(k3());
        }
        View view2 = this.n1;
        if (view2 != null) {
            view2.setEnabled(k3());
        }
        T3();
        if (k3()) {
            return;
        }
        this.s1 = false;
    }

    @Override // net.metaquotes.channels.p
    protected void Q2() {
    }

    @Override // net.metaquotes.channels.p, net.metaquotes.channels.n
    public void D2(Menu menu, MenuInflater menuInflater) {
    }
}
