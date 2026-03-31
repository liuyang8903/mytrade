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
import defpackage.av;
import defpackage.b22;
import defpackage.bv;
import defpackage.c42;
import defpackage.cz;
import defpackage.e21;
import defpackage.e42;
import defpackage.e82;
import defpackage.h81;
import defpackage.h9;
import defpackage.hb2;
import defpackage.ih0;
import defpackage.kd3;
import defpackage.lf0;
import defpackage.lz1;
import defpackage.ma2;
import defpackage.mz1;
import defpackage.n80;
import defpackage.nh0;
import defpackage.nu;
import defpackage.p11;
import defpackage.pk2;
import defpackage.py1;
import defpackage.pz1;
import defpackage.qy1;
import defpackage.s61;
import defpackage.sc3;
import defpackage.ss1;
import defpackage.td3;
import defpackage.tg0;
import defpackage.vx;
import defpackage.x82;
import defpackage.ze;
import defpackage.zx1;
import java.io.File;
import java.util.List;
import java.util.Objects;
import net.metaquotes.channels.ChatFragmentOld;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatFragmentOld extends q1 implements View.OnClickListener, TextView.OnEditorActionListener, ViewTreeObserver.OnGlobalLayoutListener {
    public static final int W1 = ma2.e0 + 1;
    public static final int X1 = ma2.d0 + 1;
    b22 A1;
    mz1 B1;
    e2 C1;
    ih0 D1;
    lz1 E1;
    kd3 F1;
    DownloadDispatcher G1;
    h81 H1;
    pk2 I1;
    ss1 J1;
    x82 K1;
    pz1 L1;
    td3 M1;
    e42 N1;
    private long j1;
    private View k1;
    private View l1;
    private View m1;
    private View n1;
    private View o1;
    private EditText p1;
    private q0 q1;
    private ze r1;
    private int t1;
    private String v1;
    private RecyclerView x1;
    private Integer y1;
    private Integer z1;
    private boolean s1 = false;
    private int u1 = 0;
    private File w1 = null;
    private final nh0 O1 = new nh0().Z(new e21() { // from class: ut
        @Override // defpackage.e21
        public final void a(Object obj) {
            ChatFragmentOld.this.Z3((h9) obj);
        }
    });
    private final e82 P1 = new a();
    private final e82 Q1 = new b();
    private Runnable R1 = new c();
    private final e82 S1 = new d();
    private final e82 T1 = new e();
    private final e82 U1 = new f();
    private final qy1 V1 = new g();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements e82 {
        a() {
        }

        @Override // defpackage.e82
        public void a(int i, int i2, Object obj) {
            ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
            RecyclerView recyclerView = chatFragmentOld.Q0;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(chatFragmentOld.R1);
            }
            ChatFragmentOld.this.l3().c();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements e82 {
        b() {
        }

        @Override // defpackage.e82
        public void a(int i, int i2, Object obj) {
            ChatFragmentOld.this.j4();
            ChatFragmentOld.this.l3().b();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatFragmentOld.this.l3().c();
            ChatFragmentOld.this.l3().d();
            ChatFragmentOld.this.x3();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements e82 {
        d() {
        }

        @Override // defpackage.e82
        public void a(int i, int i2, Object obj) {
            ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
            chatFragmentOld.w3(6, i2 != 0, chatFragmentOld.j1);
            if (i2 != 0 || i == 0) {
                return;
            }
            ChatFragmentOld.this.n3(1);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e implements e82 {
        e() {
        }

        @Override // defpackage.e82
        public void a(int i, int i2, Object obj) {
            if (ChatFragmentOld.this.H() == null) {
                return;
            }
            if (i == 3 || i == 4 || i == 5) {
                ChatFragmentOld.this.V3();
                ChatFragmentOld.this.W3();
                ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
                chatFragmentOld.w3(i, i2 != 0, chatFragmentOld.j1);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f implements e82 {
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

        @Override // defpackage.e82
        public void a(int i, int i2, final Object obj) {
            FragmentActivity H = ChatFragmentOld.this.H();
            if (H == null) {
                return;
            }
            ChatFragmentOld.this.V3();
            if (i == 5 && ChatFragmentOld.this.t1 != ChatFragmentOld.this.q1.a()) {
                ChatFragmentOld chatFragmentOld = ChatFragmentOld.this;
                chatFragmentOld.t1 = chatFragmentOld.q1.a();
                ChatFragmentOld.this.W3();
            }
            if (i == 0) {
                ChatFragmentOld.this.i4();
                ChatFragmentOld.this.g4();
                new s61().a(ChatFragmentOld.this.H(), ChatFragmentOld.this);
            }
            if (i == 1 && (obj instanceof Long) && ((Long) obj).longValue() == ChatFragmentOld.this.j1) {
                ChatFragmentOld.this.i4();
                ChatFragmentOld.this.g4();
                new s61().a(ChatFragmentOld.this.H(), ChatFragmentOld.this);
                if (ChatFragmentOld.this.q1 != null) {
                    ChatFragmentOld.this.q1.d();
                    ChatFragmentOld.this.x3();
                }
            }
            if (i == 17) {
                if (i2 < 0) {
                    if (i2 == -11) {
                        Toast.makeText(H, hb2.y0, 1).show();
                        return;
                    } else {
                        Toast.makeText(H, hb2.x0, 1).show();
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
                    Toast.makeText(H, resources.getString(hb2.j, J.name), 1).show();
                    return;
                }
                return;
            }
            if (i == -2) {
                if (i2 == -2) {
                    Toast.makeText(H, H.getResources().getString(hb2.s0), 1).show();
                    return;
                }
                return;
            }
            if (i == 16) {
                if (i2 == -9) {
                    Toast.makeText(H, hb2.S, 1).show();
                }
            } else {
                if (i != 14 || i2 <= 0 || obj == null) {
                    if (i == 23) {
                        Toast.makeText(H, (i2 == 0 || (obj instanceof Long ? ((Long) obj).longValue() : 0L) == 0) ? hb2.a0 : hb2.b0, 1).show();
                        ChatFragmentOld.this.g4();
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class g implements qy1 {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(ChatMessage chatMessage, View view, View view2) {
            ChatFragmentOld.this.h4(chatMessage, view, view2);
        }

        @Override // defpackage.qy1
        public /* synthetic */ void b(Object obj) {
            py1.a(this, obj);
        }

        @Override // defpackage.qy1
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
            if (sc3.d(ChatFragmentOld.this.s0())) {
                sc3.b(ChatFragmentOld.this.H(), ChatFragmentOld.this.s0());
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class h implements qy1 {
        h() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(n80 n80Var) {
            ChatMessage chatMessage;
            if (n80Var instanceof bv) {
                chatMessage = ChatFragmentOld.this.C1.k0(((bv) n80Var).g());
            } else {
                chatMessage = null;
            }
            if (chatMessage == null || n80Var.c() != ma2.b0) {
                return;
            }
            ChatFragmentOld.this.X0.s(chatMessage);
        }
    }

    private void R3() {
        new androidx.recyclerview.widget.i(new cz(N(), new cz.a() { // from class: bu
            @Override // cz.a
            public final void a(int i) {
                ChatFragmentOld.this.X3(i);
            }
        })).m(this.Q0);
        this.Q0.setItemAnimator(null);
    }

    private NotificationManager S3() {
        Context N = N();
        if (N != null) {
            return (NotificationManager) N.getSystemService("notification");
        }
        return null;
    }

    private int T3(View view) {
        return view.getParent() == view.getRootView() ? view.getTop() : view.getTop() + T3((View) view.getParent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V3() {
        if (!this.s1 || this.u1 == Integer.MAX_VALUE) {
            ChatDialog J = this.C1.J(this.j1);
            this.u1 = this.C1.C0(this.j1);
            this.s1 = this.C1.I0(J);
            this.q1.d();
            x3();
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
    public void W3() {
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
            this.Q0.post(new Runnable() { // from class: au
                @Override // java.lang.Runnable
                public final void run() {
                    ChatFragmentOld.this.Y3();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3(int i) {
        Object S = this.q1.S(i, false);
        if (S instanceof ChatMessage) {
            this.X0.s((ChatMessage) S);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y3() {
        int a2 = (this.q1.a() - k3(this.Q0)) - 1;
        this.W0 = a2;
        s3(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3(h9 h9Var) {
        this.X0.i(h9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a4(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            this.w1 = nu.d(this, X1);
        } else if (i == 1) {
            nu.c(this, W1);
        } else {
            if (i != 2) {
                return;
            }
            nu.a(this, W1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4(View view, boolean z) {
        if (z) {
            return;
        }
        U3(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c4() {
        this.X0.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d4(ChatMessage chatMessage) {
        if (chatMessage != null) {
            sc3.h(H(), this.p1);
        }
    }

    private void f4(int i) {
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
    public void g4() {
        ChatDialog J = this.C1.J(this.j1);
        if (this.o1 != null) {
            if (vx.a(J)) {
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
    public void h4(ChatMessage chatMessage, View view, View view2) {
        c42 c42Var = new c42(H(), this.Y0);
        c42Var.u(new h());
        c42Var.v(view, view2);
        this.Y0.l(chatMessage.id, this.j1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i4() {
        ChatDialog J = this.C1.J(this.j1);
        String a2 = lf0.a(J);
        if (J == null || TextUtils.isEmpty(a2)) {
            H2(hb2.G1);
        } else {
            I2(a2);
            G2(lf0.f(this.C1, J, N()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j4() {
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
                this.X0.g(new h9(Uri.fromFile(file).toString(), null));
            }
        }
        if (i != W1 || intent == null || H == null) {
            return;
        }
        Uri data = intent.getData();
        tg0 a2 = tg0.a(H(), data);
        if (a2 != null && ((c2 = a2.c()) == null || !c2.contains("image"))) {
            str = a2.b();
        }
        this.X0.g(new h9(data.toString(), str));
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        Bundle L = L();
        if (L != null) {
            this.j1 = L.getLong("chat_id");
            this.v1 = L.getString("chat_send");
        }
        androidx.lifecycle.q j = this.X0.j();
        final nh0 nh0Var = this.O1;
        Objects.requireNonNull(nh0Var);
        j.j(this, new zx1() { // from class: wt
            @Override // defpackage.zx1
            public final void d(Object obj) {
                nh0.this.S((List) obj);
            }
        });
    }

    protected void U3(View view) {
        FragmentActivity H = H();
        if (H == null) {
            return;
        }
        ((InputMethodManager) H.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public void e4() {
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        if (resources == null) {
            return;
        }
        r rVar = new r(H, this.I1);
        CharSequence[] charSequenceArr = {resources.getString(hb2.N0), resources.getString(hb2.P0), resources.getString(hb2.O0)};
        rVar.m(resources.getString(hb2.h));
        rVar.j(charSequenceArr, new DialogInterface.OnClickListener() { // from class: vt
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatFragmentOld.this.a4(dialogInterface, i);
            }
        });
        U3(s0());
        this.N1.d(rVar);
        this.q1.O();
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        ChatDialog J = this.C1.J(this.j1);
        L2(J, true);
        RecyclerView recyclerView = this.Q0;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.q1);
        }
        x82.f(J == null ? 0L : J.id);
        this.C1.d1(J != null ? J.id : 0L);
        Publisher.subscribe(1020, this.U1);
        Publisher.subscribe(1008, this.S1);
        Publisher.subscribe(1020, this.T1);
        Publisher.subscribe(1040, this.Q1);
        Publisher.subscribe(1039, this.P1);
        i4();
        g4();
        this.K1.q(H());
        w3(4, false, this.j1);
        if (J != null) {
            V3();
            NotificationManager S3 = S3();
            if (S3 != null) {
                S3.cancel(String.valueOf(J.id), 0);
            }
            View s0 = s0();
            if (s0 != null) {
                s0.getViewTreeObserver().addOnGlobalLayoutListener(this);
            }
            W3();
        }
    }

    @Override // net.metaquotes.channels.l
    protected av l3() {
        return this.q1;
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        ChatDialog J = this.C1.J(this.j1);
        L2(J, false);
        this.C1.K(J);
        this.C1.d1(0L);
        x82.u();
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

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        ChatDialog J = this.C1.J(this.j1);
        this.q1 = new q0(J, null, H(), this.A1, this.V1, this.C1, this.D1, this.E1, this.F1, this.G1, this.L1, this.M1);
        this.o1 = view.findViewById(ma2.r);
        EditText editText = (EditText) view.findViewById(ma2.u2);
        this.p1 = editText;
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: xt
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    ChatFragmentOld.this.b4(view2, z);
                }
            });
            this.p1.setOnEditorActionListener(this);
            this.p1.setFilters(new InputFilter[]{new InputFilter.LengthFilter(5120)});
        }
        this.k1 = view.findViewById(ma2.D3);
        this.l1 = view.findViewById(ma2.K);
        View findViewById = view.findViewById(ma2.j);
        this.n1 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View view2 = this.l1;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        this.m1 = view.findViewById(ma2.t);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(ma2.k);
        this.x1 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.O1);
        }
        this.r1 = new ze(N(), view, this.C1).w(new p11() { // from class: yt
            @Override // defpackage.p11
            public final void a() {
                ChatFragmentOld.this.c4();
            }
        });
        this.X0.e.j(t0(), new zx1() { // from class: zt
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatFragmentOld.this.d4((ChatMessage) obj);
            }
        });
        if (vx.a(J)) {
            R3();
        }
    }

    @Override // net.metaquotes.channels.l
    protected void o3() {
        if (this.s1) {
            this.C1.I0(this.C1.J(this.j1));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == ma2.j) {
            e4();
        } else if (id == ma2.K) {
            this.C1.i1(this.C1.J(this.j1));
            this.q1.O();
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        this.X0.p();
        U3(textView);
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
            int T3 = (T3(this.o1) + this.o1.getHeight()) - rect.bottom;
            if (T3 != 0) {
                ViewGroup.LayoutParams layoutParams = this.m1.getLayoutParams();
                int i = layoutParams.height + T3;
                layoutParams.height = i;
                if (i < 0) {
                    layoutParams.height = 0;
                }
                this.m1.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // net.metaquotes.channels.l
    protected void p3() {
        if (this.s1) {
            this.C1.H0(this.C1.J(this.j1));
        }
    }

    @Override // net.metaquotes.channels.l
    protected void r3(int i, int i2) {
        Integer num = this.y1;
        if (num != null && this.z1 != null) {
            if (i > num.intValue()) {
                for (int intValue = this.y1.intValue(); intValue < i; intValue++) {
                    f4(intValue);
                }
            }
            if (this.z1.intValue() > i2) {
                for (int intValue2 = this.z1.intValue(); intValue2 > i2; intValue2--) {
                    f4(intValue2);
                }
            }
        }
        this.y1 = Integer.valueOf(i);
        this.z1 = Integer.valueOf(i2);
    }

    @Override // net.metaquotes.channels.l
    protected void u3() {
        super.u3();
        View view = this.k1;
        if (view != null) {
            view.setEnabled(m3());
        }
        View view2 = this.n1;
        if (view2 != null) {
            view2.setEnabled(m3());
        }
        V3();
        if (m3()) {
            return;
        }
        this.s1 = false;
    }

    @Override // net.metaquotes.channels.p
    protected void S2() {
    }

    @Override // net.metaquotes.channels.p, net.metaquotes.channels.n
    public void E2(Menu menu, MenuInflater menuInflater) {
    }
}
