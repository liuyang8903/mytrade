package net.metaquotes.channels;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.navigation.fragment.NavHostFragment;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.bh1;
import defpackage.bn2;
import defpackage.bu0;
import defpackage.c12;
import defpackage.c22;
import defpackage.dh0;
import defpackage.eh0;
import defpackage.f52;
import defpackage.fh0;
import defpackage.gh0;
import defpackage.gm1;
import defpackage.h3;
import defpackage.ha1;
import defpackage.ij1;
import defpackage.j02;
import defpackage.j20;
import defpackage.jl1;
import defpackage.kt2;
import defpackage.lt1;
import defpackage.ly;
import defpackage.mt0;
import defpackage.n31;
import defpackage.n7;
import defpackage.ny1;
import defpackage.ol0;
import defpackage.p12;
import defpackage.p91;
import defpackage.pf1;
import defpackage.r3;
import defpackage.r4;
import defpackage.sc1;
import defpackage.sh1;
import defpackage.t3;
import defpackage.t92;
import defpackage.wd2;
import defpackage.wt0;
import defpackage.x12;
import defpackage.xy2;
import defpackage.z5;
import defpackage.zt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.metaquotes.channels.ChatLoginDialog;
import net.metaquotes.channels.a2;
import net.metaquotes.channels.d;
import net.metaquotes.channels.h;
import net.metaquotes.channels.h2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatLoginDialog extends r1 {
    private String L0;
    private View M0;
    private View N0;
    private View O0;
    private View P0;
    gm1 Q0;
    t92 R0;
    d2 S0;
    kt2 T0;
    r4 U0;
    n31 V0;
    wd2 W0;
    n7 X0;
    ny1 Y0;
    ha1 Z0;
    sh1 a1;
    dh0 b1;
    private o c1;
    private TextInputLayout d1;
    private TextInputLayout e1;
    private TextInputLayout f1;
    private TextView g1;
    private TextView h1;
    private TextView i1;
    private LinearLayout l1;
    private SignInButton m1;
    private ViewTreeObserver.OnGlobalLayoutListener n1;
    private View o1;
    private TextView p1;
    private boolean q1;
    private com.google.android.gms.auth.api.signin.b r1;
    private t3 s1;
    private View j1 = null;
    private View k1 = null;
    private final f52 t1 = new e();
    private final f52 u1 = new m();
    private final f52 v1 = new a();
    private final f52 w1 = new b();
    private final f52 x1 = new c();
    boolean y1 = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f52 {
        a() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to authorize account: Network error.");
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(net.metaquotes.channels.h hVar) {
            if (hVar instanceof h.b) {
                ChatLoginDialog.this.V0.a("Chat", "User authorized without MQ ID. Notifications are disabled.");
                ChatLoginDialog.this.W3();
            }
            if (hVar instanceof h.a) {
                ChatLoginDialog.this.V0.a("Chat", "User authorized.");
                ChatLoginDialog.this.W3();
            }
            if (hVar instanceof net.metaquotes.channels.d) {
                ChatLoginDialog.this.R3((net.metaquotes.channels.d) hVar);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements f52 {
        b() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to register (Google OAuth) account: Network error.");
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(j20 j20Var) {
            if (j20Var.b() instanceof h.a) {
                ChatLoginDialog.this.V0.a("Chat", "Google auth success.");
                ChatLoginDialog.this.U0.a("MQL5 Register Signin Google");
            }
            net.metaquotes.channels.h b = j20Var.b();
            if (b instanceof d.b) {
                d.b bVar = (d.b) b;
                boolean equals = "UserName".equals(bVar.a());
                boolean equals2 = "Email".equals(bVar.a());
                if (equals || equals2) {
                    ChatLoginDialog.this.U0.a("MQL5 Register Error");
                    bu0 bu0Var = (bu0) j20Var.a();
                    ChatLoginDialog.this.S0.r(new wt0(bu0Var.c(), bu0Var.a(), ChatLoginDialog.this.x1));
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements f52 {
        c() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to register account: Network error");
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(net.metaquotes.channels.h hVar) {
            if (hVar instanceof h.a) {
                ChatLoginDialog.this.V0.a("Chat", "Google auth success.");
                ChatLoginDialog.this.U0.a("MQL5 Register Google");
                ChatLoginDialog.this.W3();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class d {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[p91.values().length];
            c = iArr;
            try {
                iArr[p91.ERR_NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[p91.ERR_NOT_MATCH_PATTERN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[p91.ERR_AUTO_LOGIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[p91.ERR_NUM_OR_LETTERS_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[p91.VALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[p91.ERR_EMPTY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[lt1.values().length];
            b = iArr2;
            try {
                iArr2[lt1.ERR_EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[lt1.ERR_NOT_MATCH_PATTERN.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[lt1.VALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[fh0.values().length];
            a = iArr3;
            try {
                iArr3[fh0.ERR_FAKE_EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[fh0.ERR_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[fh0.ERR_NOT_MATCH_PATTERN.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[fh0.ERR_LENGTH_MIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[fh0.VALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements f52 {
        e() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("MQL5 Registration", "Failed to get list of Google accounts: " + exc.getMessage());
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (list.isEmpty()) {
                return;
            }
            ChatLoginDialog chatLoginDialog = ChatLoginDialog.this;
            chatLoginDialog.b4(chatLoginDialog.f1, (String) list.get(0));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f implements ViewTreeObserver.OnGlobalLayoutListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ChatLoginDialog.this.i3(ChatLoginDialog.this.c1 == o.REGISTER_START ? ChatLoginDialog.this.f1 : ChatLoginDialog.this.e1);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.q3();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class h implements View.OnClickListener {
        final /* synthetic */ ij1 m;

        h(ij1 ij1Var) {
            this.m = ij1Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.U0.a("MQL5 Signin Link Registration Click");
            ChatLoginDialog.this.a1.a(this.m, true);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class i implements DialogInterface.OnClickListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            EditText editText = ChatLoginDialog.this.e1.getEditText();
            if (editText != null) {
                xy2.h(ChatLoginDialog.this.N(), editText);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.r3();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class k implements View.OnClickListener {
        final /* synthetic */ String m;
        final /* synthetic */ String n;

        k(String str, String str2) {
            this.m = str;
            this.n = str2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = ChatLoginDialog.this.d1.getEditText();
            if (editText != null) {
                String trim = editText.getText().toString().trim();
                if (new a2().b(trim).b) {
                    ChatLoginDialog.this.a4(trim, this.m, this.n);
                } else {
                    ChatLoginDialog.this.d1.setError(ChatLoginDialog.this.o0(x12.b1));
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class l implements View.OnClickListener {
        final /* synthetic */ ij1 m;

        l(ij1 ij1Var) {
            this.m = ij1Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.U0.a("MQL5 Register Link Signin Click");
            ChatLoginDialog.this.a1.a(this.m, false);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class m implements f52 {
        m() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to register account: Network error.");
            ChatLoginDialog.this.A3();
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(net.metaquotes.channels.h hVar) {
            if (hVar instanceof h.a) {
                ChatLoginDialog.this.V0.a("Chat", "Registration success.");
                ChatLoginDialog.this.U0.a("MQL5 Register");
                ChatLoginDialog chatLoginDialog = ChatLoginDialog.this;
                chatLoginDialog.t3(chatLoginDialog.f1);
                ChatLoginDialog chatLoginDialog2 = ChatLoginDialog.this;
                chatLoginDialog2.t3(chatLoginDialog2.d1);
                ChatLoginDialog.this.n3(o.REGISTER_SUCCESS);
            }
            if (hVar instanceof d.b) {
                d.b bVar = (d.b) hVar;
                String a = bVar.a();
                if ("Email".equalsIgnoreCase(a)) {
                    ChatLoginDialog.this.e4(bVar.b());
                }
                if ("UserName".equalsIgnoreCase(a)) {
                    ChatLoginDialog.this.U0.a("MQL5 Register Invalid Login");
                    ChatLoginDialog.this.f4(bVar.b());
                }
            }
            ChatLoginDialog.this.A3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface n {
        void a();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private enum o {
        LOGIN_START,
        REGISTER_START,
        REGISTER_SUCCESS
    }

    private void C3() {
        this.e1.setErrorEnabled(false);
        this.e1.setError("");
    }

    private void E3() {
        j3(this.d1);
        j3(this.e1);
        j3(this.f1);
    }

    private void F3() {
        this.l1.setVisibility(0);
        com.google.android.gms.auth.api.signin.b a2 = com.google.android.gms.auth.api.signin.a.a(R1(), new GoogleSignInOptions.a(GoogleSignInOptions.x).d(o0(x12.Y0)).b().a());
        this.r1 = a2;
        a2.s();
        s3(this.m1);
        this.m1.setOnClickListener(new View.OnClickListener() { // from class: bu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatLoginDialog.this.K3(view);
            }
        });
    }

    private void G3() {
        this.n1 = new f();
        if (this.R0.a()) {
            return;
        }
        this.d1.getViewTreeObserver().addOnGlobalLayoutListener(this.n1);
    }

    private void H3() {
        if (z3()) {
            F3();
            return;
        }
        View view = this.o1;
        if (view != null) {
            view.setVisibility(8);
        }
        LinearLayout linearLayout = this.l1;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    private boolean I3() {
        return !(L() != null ? r0.getBoolean("registration") : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J3(TextInputLayout textInputLayout, View view, boolean z) {
        T3(view, z);
        if (!TextUtils.isEmpty(textInputLayout.getEditText().getText().toString()) || z) {
            l3(textInputLayout);
        } else {
            k3(textInputLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        this.U0.a(I3() ? "MQL5 Signin Google Click" : "MQL5 Register Google Click");
        startActivityForResult(this.r1.q(), 9001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L3(ActivityResult activityResult) {
        try {
            Intent a2 = activityResult.a();
            ArrayList arrayList = new ArrayList();
            if (a2 != null && a2.hasExtra("authAccount")) {
                arrayList.add(a2.getStringExtra("authAccount"));
            }
            this.t1.a(arrayList);
        } catch (Exception e2) {
            this.t1.b(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M3(fh0 fh0Var, String str) {
        this.U0.a("MQL5 Register Invalid Email");
        f4(o0(x12.c1));
        int i2 = d.a[fh0Var.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                e4(o0(x12.Q0));
                return;
            }
            return;
        }
        this.V0.a("EmailValidator", "Domain for email " + str + " in black list");
        this.U0.b(new ol0(this.b1.b(str)));
        e4(o0(x12.n1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N3(a2.a aVar) {
        this.U0.a("MQL5 Register Invalid Login");
        f4(o0(x12.c1));
        if (d.c[aVar.a.ordinal()] != 6) {
            return;
        }
        f4(o0(x12.d1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        p3();
    }

    private void P3(String str, String str2) {
        k4();
        this.S0.r(new wt0(str, str2, this.x1));
    }

    private void Q3(String str, String str2, String str3) {
        if (this.c1 == o.REGISTER_START) {
            q4(str, str2, str3);
        } else {
            P3(str2, str3);
        }
    }

    private void S3(boolean z) {
        TextInputLayout textInputLayout;
        EditText editText;
        if (z && !this.q1 && (textInputLayout = this.f1) != null && TextUtils.isEmpty(textInputLayout.getError()) && (editText = this.f1.getEditText()) != null && TextUtils.isEmpty(editText.getText())) {
            new mt0().a(R1(), this.s1, this.t1);
            this.q1 = true;
        }
        if (z && !I3()) {
            this.U0.a("MQL5 Register Email Focus");
        }
        TextInputLayout textInputLayout2 = this.f1;
        if (textInputLayout2 == null || z) {
            return;
        }
        t3(textInputLayout2);
    }

    private void T3(View view, boolean z) {
        int id = view.getId();
        if (id == c12.Z2) {
            V3(z);
        } else if (id == c12.f2) {
            U3(z);
        } else if (id == c12.a1) {
            S3(z);
        }
    }

    private void U3(boolean z) {
        if (z) {
            this.U0.a(I3() ? "MQL5 Signin Login Focus" : "MQL5 Register Login Focus");
        } else {
            t3(this.d1);
        }
    }

    private void V3(boolean z) {
        if (z && I3()) {
            this.U0.a("MQL5 Signin Password Focus");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W3() {
        o3();
        this.U0.a("MQL5 Login");
        if (this.R0.a()) {
            this.Q0.c(this);
        }
        jl1.a aVar = new jl1.a();
        int i2 = c12.J2;
        aVar.g(i2, true);
        this.Q0.b(c12.v0, i2, null, aVar.a());
    }

    private void X3() {
        EditText editText = this.d1.getEditText();
        if (editText == null) {
            return;
        }
        final String trim = editText.getText().toString().trim();
        n nVar = null;
        if (trim.contains("@")) {
            final fh0 c2 = new gh0(this.b1).c(trim);
            if (c2 != fh0.VALID) {
                nVar = new n() { // from class: net.metaquotes.channels.n0
                    @Override // net.metaquotes.channels.ChatLoginDialog.n
                    public final void a() {
                        ChatLoginDialog.this.M3(c2, trim);
                    }
                };
            }
        } else {
            final a2.a b2 = new a2().b(trim);
            if (!b2.b) {
                nVar = new n() { // from class: net.metaquotes.channels.o0
                    @Override // net.metaquotes.channels.ChatLoginDialog.n
                    public final void a() {
                        ChatLoginDialog.this.N3(b2);
                    }
                };
            }
        }
        if (nVar != null) {
            nVar.a();
            return;
        }
        t3(this.d1);
        this.g1.setVisibility(4);
        EditText editText2 = this.e1.getEditText();
        if (editText2 == null) {
            return;
        }
        String obj = editText2.getText().toString();
        h2.a b3 = new h2().b(obj);
        if (!b3.a) {
            i4(b3.b);
        } else {
            C3();
            o4(trim, obj);
        }
    }

    private void Y3() {
        boolean z;
        EditText editText = this.d1.getEditText();
        if (editText == null) {
            return;
        }
        String trim = editText.getText().toString().trim();
        EditText editText2 = this.f1.getEditText();
        if (editText2 == null) {
            return;
        }
        String obj = editText2.getText().toString();
        boolean z2 = false;
        if (new a2().b(trim).b) {
            t3(this.d1);
            this.g1.setVisibility(4);
            z = true;
        } else {
            this.U0.a("MQL5 Register Invalid Login");
            f4(o0(x12.c1));
            z = false;
        }
        int i2 = d.a[new gh0(this.b1).c(obj).ordinal()];
        if (i2 == 1) {
            this.V0.a("EmailValidator", "Domain for email " + obj + " in black list");
            this.U0.b(new ol0(this.b1.b(obj)));
            u3(this.f1);
            e4(o0(x12.n1));
        } else if (i2 == 2 || i2 == 3 || i2 == 4) {
            this.U0.a("MQL5 Register Invalid Email");
            e4(o0(x12.Q0));
        } else if (i2 == 5) {
            t3(this.f1);
            this.h1.setVisibility(4);
            z2 = true;
        }
        if (z && z2) {
            p4(trim, obj);
        }
    }

    private boolean Z3(o oVar) {
        View s0 = s0();
        if (s0 == null) {
            return false;
        }
        d4(oVar);
        E3();
        Resources resources = s0.getResources();
        this.L0 = this.T0.getDefault().getLanguage();
        n4(resources);
        A3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a4(String str, String str2, String str3) {
        l4();
        this.S0.r(new bu0(str, str2, str3, this.w1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b4(TextInputLayout textInputLayout, String str) {
        EditText editText = textInputLayout.getEditText();
        if (editText == null) {
            return;
        }
        editText.setText(str);
        if (TextUtils.isEmpty(str)) {
            k3(textInputLayout);
        } else {
            l3(textInputLayout);
        }
    }

    private void c4(String str) {
        this.h1.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.h1.setText(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000a, code lost:
    
        if (r2 != 2) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d4(net.metaquotes.channels.ChatLoginDialog.o r2) {
        /*
            r1 = this;
            int r2 = r2.ordinal()
            if (r2 == 0) goto L13
            r0 = 1
            if (r2 == r0) goto Ld
            r0 = 2
            if (r2 == r0) goto L13
            goto L18
        Ld:
            int r2 = defpackage.x12.x1
            r1.G2(r2)
            goto L18
        L13:
            int r2 = defpackage.x12.m1
            r1.G2(r2)
        L18:
            r2 = 0
            r1.F2(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.ChatLoginDialog.d4(net.metaquotes.channels.ChatLoginDialog$o):void");
    }

    private void h4(Resources resources) {
        ij1 o2 = NavHostFragment.o2(this);
        xy2.g(this.p1, resources.getColor(j02.v), o0(x12.r1), new l(o2), this.L0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3(View view) {
        try {
            View s0 = s0();
            if (s0 == null) {
                return;
            }
            View findViewById = s0.findViewById(c12.i2);
            int x3 = x3(view);
            int height = (int) (s0.getHeight() * 0.6d);
            if (height == 0) {
                return;
            }
            if (this.n1 != null) {
                this.d1.getViewTreeObserver().removeOnGlobalLayoutListener(this.n1);
            }
            if (x3 > height) {
                View findViewById2 = s0.findViewById(c12.k4);
                findViewById.setVisibility(8);
                findViewById2.setPadding(0, 0, 0, 0);
            }
        } catch (IllegalStateException | NullPointerException unused) {
        }
    }

    private void i4(lt1 lt1Var) {
        this.U0.a("MQL5 Signin Invalid Login Password");
        if (d.b[lt1Var.ordinal()] != 1) {
            return;
        }
        g4(o0(x12.B1));
    }

    private void j3(final TextInputLayout textInputLayout) {
        EditText editText;
        if (textInputLayout == null || (editText = textInputLayout.getEditText()) == null) {
            return;
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: du
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ChatLoginDialog.this.J3(textInputLayout, view, z);
            }
        });
    }

    private void j4(String str) {
        this.h1.setVisibility(0);
        this.h1.setText(str);
    }

    private void k3(TextInputLayout textInputLayout) {
        if (textInputLayout == null) {
            return;
        }
        textInputLayout.setPadding(0, (int) pf1.b(0.0f), 0, 0);
    }

    private void l3(TextInputLayout textInputLayout) {
        if (textInputLayout == null) {
            return;
        }
        textInputLayout.setPadding(0, (int) pf1.b(6.0f), 0, 0);
    }

    private o m3(Bundle bundle) {
        return (bundle == null || !bundle.getBoolean("registration", true)) ? o.LOGIN_START : o.REGISTER_START;
    }

    private void m4(Resources resources) {
        ij1 o2 = NavHostFragment.o2(this);
        xy2.g(this.p1, resources.getColor(j02.v), o0(x12.s1), new h(o2), this.L0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(o oVar) {
        this.c1 = oVar;
        if (Z3(oVar)) {
            int ordinal = oVar.ordinal();
            if (ordinal == 0) {
                r4();
            } else if (ordinal == 1) {
                s4();
            } else {
                if (ordinal != 2) {
                    return;
                }
                t4();
            }
        }
    }

    private void n4(Resources resources) {
        if (this.i1 != null) {
            int color = resources.getColor(j02.v);
            String string = resources.getString(x12.t1);
            SpannableString spannableString = new SpannableString(string);
            int indexOf = string.indexOf("mql5.com");
            if (indexOf >= 0) {
                spannableString.setSpan(new ForegroundColorSpan(color), indexOf, indexOf + 8, 33);
            }
            this.i1.setText(spannableString);
            this.i1.setOnClickListener(new g());
        }
    }

    private void o3() {
        EditText editText;
        TextInputLayout textInputLayout = this.e1;
        if (textInputLayout == null || (editText = textInputLayout.getEditText()) == null) {
            return;
        }
        editText.setText((CharSequence) null);
    }

    private void o4(String str, String str2) {
        if (str == null || str2 == null) {
            this.U0.a("MQL5 Signin Error");
        } else {
            this.S0.r(new zt(str, str2, this.v1));
        }
    }

    private void p3() {
        this.U0.a("MQL5 Signin Click");
        X3();
    }

    private void p4(String str, String str2) {
        this.W0.putString("email", str2);
        this.S0.r(new ly(str, str2, this.u1));
        l4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3() {
        ((bh1) this.Y0.get()).h(String.format("https://www.mql5.com/%s/", this.Z0.a(Locale.getDefault()))).g("login").e("mql5.com").f(H());
    }

    private void q4(String str, String str2, String str3) {
        this.h1.setVisibility(0);
        this.g1.setVisibility(8);
        this.o1.setVisibility(8);
        this.p1.setVisibility(8);
        this.e1.setVisibility(8);
        this.f1.setVisibility(8);
        this.m1.setVisibility(8);
        this.h1.setText(x12.o1);
        EditText editText = this.d1.getEditText();
        if (editText != null) {
            editText.setText(str);
            if (TextUtils.isEmpty(str)) {
                k3(this.d1);
            } else {
                l3(this.d1);
            }
        }
        this.j1.setOnClickListener(new k(str2, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3() {
        this.U0.a("MQL5 Register Click");
        Y3();
    }

    private void r4() {
        this.d1.setVisibility(0);
        this.e1.setVisibility(0);
        this.k1.setVisibility(0);
        this.P0.setVisibility(0);
        this.g1.setVisibility(0);
        this.h1.setVisibility(0);
        this.m1.setVisibility(0);
        this.o1.setVisibility(0);
        this.j1.setVisibility(8);
        this.O0.setVisibility(8);
        this.f1.setVisibility(8);
        this.g1.setText(x12.q1);
        this.h1.setText(x12.p1);
        EditText editText = this.d1.getEditText();
        if (editText != null && TextUtils.isEmpty(editText.getText().toString())) {
            String C = this.S0.C();
            if (!TextUtils.isEmpty(C)) {
                editText.setText(C);
            }
        }
        View s0 = s0();
        if (s0 != null) {
            m4(s0.getResources());
        }
        H3();
        this.k1.setOnClickListener(new View.OnClickListener() { // from class: cu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatLoginDialog.this.O3(view);
            }
        });
    }

    private void s3(SignInButton signInButton) {
        signInButton.setSize(1);
        signInButton.setColorScheme(1);
        for (int i2 = 0; i2 < signInButton.getChildCount(); i2++) {
            View childAt = signInButton.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setPadding((int) (childAt.getContext().getResources().getDisplayMetrics().density * 22.0f), 0, 0, 0);
            }
        }
    }

    private void s4() {
        this.d1.setVisibility(0);
        this.f1.setVisibility(0);
        this.O0.setVisibility(0);
        this.p1.setVisibility(0);
        this.P0.setVisibility(4);
        this.e1.setVisibility(8);
        b4(this.f1, this.W0.getString("email", null));
        this.h1.setText(x12.u1);
        View s0 = s0();
        if (s0 != null) {
            h4(s0.getResources());
        }
        H3();
        TextInputLayout textInputLayout = this.d1;
        if (textInputLayout != null && textInputLayout.getEditText() != null) {
            this.d1.getEditText().setText((CharSequence) null);
        }
        this.j1.setOnClickListener(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3(TextInputLayout textInputLayout) {
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setTextColor(i0().getColor(j02.w));
            textInputLayout.setErrorEnabled(false);
            textInputLayout.setError("");
        }
    }

    private void t4() {
        Context context;
        View s0 = s0();
        if (s0 == null || (context = s0.getContext()) == null) {
            return;
        }
        r4();
        sc1 sc1Var = new sc1(context, c22.d);
        sc1Var.o(x12.w1);
        sc1Var.g(o0(x12.v1));
        sc1Var.l(x12.Q1, new i());
        sc1Var.q();
    }

    private void u3(TextInputLayout textInputLayout) {
        textInputLayout.setErrorEnabled(true);
        textInputLayout.setError(" ");
    }

    private int v3() {
        return i0().getColor(j02.y);
    }

    private String w3(net.metaquotes.channels.h hVar) {
        return hVar instanceof d.a ? o0(x12.c) : hVar instanceof d.c ? o0(x12.a) : o0(x12.b);
    }

    private int x3(View view) {
        return view.getParent() == view.getRootView() ? view.getTop() : view.getTop() + x3((View) view.getParent());
    }

    private void y3(bn2 bn2Var) {
        String str;
        boolean z;
        String str2;
        String str3;
        try {
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) bn2Var.j(z5.class);
            if (googleSignInAccount != null) {
                str = googleSignInAccount.j0();
                str2 = googleSignInAccount.d0();
                str3 = new eh0().a(str2);
                z = !TextUtils.isEmpty(str);
            } else {
                str = null;
                z = false;
                str2 = null;
                str3 = null;
            }
            if (z) {
                Q3(str3, str2, str);
            }
        } catch (z5 e2) {
            this.V0.a("Chat", "Google auth failed code=" + e2.b());
        }
    }

    private boolean z3() {
        return com.google.android.gms.common.a.m().g(N()) == 0;
    }

    public void A3() {
        B3();
        D3();
    }

    public void B3() {
        this.k1.setEnabled(true);
        this.P0.setVisibility(0);
        this.M0.setVisibility(4);
    }

    public void D3() {
        this.j1.setEnabled(true);
        this.O0.setVisibility(0);
        this.N0.setVisibility(4);
    }

    @Override // androidx.fragment.app.Fragment
    public void J0(int i2, int i3, Intent intent) {
        if (i2 == 9001) {
            y3(com.google.android.gms.auth.api.signin.a.b(intent));
        }
        super.J0(i2, i3, intent);
    }

    public void R3(net.metaquotes.channels.d dVar) {
        this.U0.a(dVar instanceof d.a ? "MQL5 Signin Invalid Login Password" : I3() ? "MQL5 Signin Error" : "MQL5 Register Error");
        j4(w3(dVar));
        u3(this.d1);
        u3(this.e1);
        this.e1.requestFocus();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.cloneInContext(new ContextThemeWrapper(N(), c22.c)).inflate(p12.t, viewGroup, false);
    }

    public void e4(String str) {
        u3(this.f1);
        c4(str);
        EditText editText = this.f1.getEditText();
        if (editText != null) {
            editText.setTextColor(v3());
            editText.requestFocus();
        }
    }

    public void f4(String str) {
        this.g1.setVisibility(0);
        this.g1.setText(str);
        u3(this.d1);
        EditText editText = this.d1.getEditText();
        if (editText != null) {
            editText.requestFocus();
            this.y1 = true;
        }
    }

    public void g4(String str) {
        this.h1.setText(str);
        u3(this.e1);
        EditText editText = this.e1.getEditText();
        if (editText != null) {
            editText.requestFocus();
            this.y1 = true;
        }
    }

    public void k4() {
        this.k1.setEnabled(false);
        this.P0.setVisibility(4);
        this.M0.setVisibility(0);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        if (this.c1 == o.REGISTER_START) {
            G2(x12.x1);
        } else {
            G2(x12.m1);
        }
        H();
    }

    public void l4() {
        this.j1.setEnabled(false);
        this.O0.setVisibility(4);
        this.N0.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        this.S0.a1();
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.k1 = view.findViewById(c12.e2);
        this.P0 = view.findViewById(c12.h2);
        this.O0 = view.findViewById(c12.y3);
        this.l1 = (LinearLayout) view.findViewById(c12.u1);
        this.m1 = (SignInButton) view.findViewById(c12.t1);
        this.j1 = view.findViewById(c12.v3);
        this.i1 = (TextView) view.findViewById(c12.B2);
        this.g1 = (TextView) view.findViewById(c12.A1);
        this.h1 = (TextView) view.findViewById(c12.a3);
        this.o1 = view.findViewById(c12.C2);
        this.p1 = (TextView) view.findViewById(c12.A2);
        this.d1 = (TextInputLayout) view.findViewById(c12.d2);
        this.f1 = (TextInputLayout) view.findViewById(c12.Z0);
        this.e1 = (TextInputLayout) view.findViewById(c12.Y2);
        this.M0 = view.findViewById(c12.g2);
        this.N0 = view.findViewById(c12.x3);
        n3(m3(L()));
        G3();
        Toolbar t2 = t2();
        if (t2 != null) {
            t2.setBackgroundResource(j02.x);
            t2.setTitleColor(j02.L);
        }
        this.s1 = D(new r3(), new h3() { // from class: au
            @Override // defpackage.h3
            public final void a(Object obj) {
                ChatLoginDialog.this.L3((ActivityResult) obj);
            }
        });
    }
}
