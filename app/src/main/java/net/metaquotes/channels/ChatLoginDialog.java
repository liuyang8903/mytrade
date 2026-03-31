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
import defpackage.a3;
import defpackage.a6;
import defpackage.af2;
import defpackage.ay0;
import defpackage.cn1;
import defpackage.dz;
import defpackage.fy0;
import defpackage.gz2;
import defpackage.h81;
import defpackage.hb2;
import defpackage.io0;
import defpackage.j30;
import defpackage.jf1;
import defpackage.k3;
import defpackage.k7;
import defpackage.l4;
import defpackage.m12;
import defpackage.m3;
import defpackage.ma2;
import defpackage.mb2;
import defpackage.nl1;
import defpackage.pk2;
import defpackage.qj0;
import defpackage.qp1;
import defpackage.qx0;
import defpackage.re1;
import defpackage.rj0;
import defpackage.rr1;
import defpackage.ru;
import defpackage.s63;
import defpackage.sc3;
import defpackage.sj0;
import defpackage.ss1;
import defpackage.t92;
import defpackage.tj0;
import defpackage.tn1;
import defpackage.y72;
import defpackage.yo2;
import defpackage.za2;
import defpackage.zh1;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.metaquotes.channels.ChatLoginDialog;
import net.metaquotes.channels.b2;
import net.metaquotes.channels.d;
import net.metaquotes.channels.h;
import net.metaquotes.channels.i2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatLoginDialog extends s1 {
    private String L0;
    private View M0;
    private View N0;
    private View O0;
    private View P0;
    ss1 Q0;
    pk2 R0;
    e2 S0;
    s63 T0;
    l4 U0;
    h81 V0;
    yo2 W0;
    k7 X0;
    y72 Y0;
    jf1 Z0;
    tn1 a1;
    qj0 b1;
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
    private m3 s1;
    private View j1 = null;
    private View k1 = null;
    private final af2 t1 = new e();
    private final af2 u1 = new m();
    private final af2 v1 = new a();
    private final af2 w1 = new b();
    private final af2 x1 = new c();
    boolean y1 = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements af2 {
        a() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to authorize account: Network error.");
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(net.metaquotes.channels.h hVar) {
            if (ChatLoginDialog.this.y0()) {
                if (hVar instanceof h.b) {
                    ChatLoginDialog.this.V0.a("Chat", "User authorized without MQ ID. Notifications are disabled.");
                    ChatLoginDialog.this.Y3();
                }
                if (hVar instanceof h.a) {
                    ChatLoginDialog.this.V0.a("Chat", "User authorized.");
                    ChatLoginDialog.this.Y3();
                }
                if (hVar instanceof net.metaquotes.channels.d) {
                    ChatLoginDialog.this.T3((net.metaquotes.channels.d) hVar);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements af2 {
        b() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to register (Google OAuth) account: Network error.");
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(j30 j30Var) {
            if (ChatLoginDialog.this.y0()) {
                if (j30Var.b() instanceof h.a) {
                    ChatLoginDialog.this.V0.a("Chat", "Google auth success.");
                    ChatLoginDialog.this.U0.a("MQL5 Register Signin Google");
                }
                net.metaquotes.channels.h b = j30Var.b();
                if (b instanceof d.b) {
                    d.b bVar = (d.b) b;
                    boolean equals = "UserName".equals(bVar.a());
                    boolean equals2 = "Email".equals(bVar.a());
                    if (equals || equals2) {
                        ChatLoginDialog.this.U0.a("MQL5 Register Error");
                        fy0 fy0Var = (fy0) j30Var.a();
                        ChatLoginDialog.this.S0.r(new ay0(fy0Var.c(), fy0Var.a(), ChatLoginDialog.this.x1));
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements af2 {
        c() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to register account: Network error");
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(net.metaquotes.channels.h hVar) {
            if (ChatLoginDialog.this.y0() && (hVar instanceof h.a)) {
                ChatLoginDialog.this.V0.a("Chat", "Google auth success.");
                ChatLoginDialog.this.U0.a("MQL5 Register Google");
                ChatLoginDialog.this.Y3();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class d {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[re1.values().length];
            c = iArr;
            try {
                iArr[re1.ERR_NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[re1.ERR_NOT_MATCH_PATTERN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[re1.ERR_AUTO_LOGIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[re1.ERR_NUM_OR_LETTERS_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[re1.VALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[re1.ERR_EMPTY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[m12.values().length];
            b = iArr2;
            try {
                iArr2[m12.ERR_EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[m12.ERR_NOT_MATCH_PATTERN.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[m12.VALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[sj0.values().length];
            a = iArr3;
            try {
                iArr3[sj0.ERR_FAKE_EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[sj0.ERR_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[sj0.ERR_NOT_MATCH_PATTERN.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[sj0.ERR_LENGTH_MIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[sj0.VALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e implements af2 {
        e() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("MQL5 Registration", "Failed to get list of Google accounts: " + exc.getMessage());
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (ChatLoginDialog.this.y0() && !list.isEmpty()) {
                ChatLoginDialog chatLoginDialog = ChatLoginDialog.this;
                chatLoginDialog.d4(chatLoginDialog.f1, (String) list.get(0));
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f implements ViewTreeObserver.OnGlobalLayoutListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ChatLoginDialog.this.k3(ChatLoginDialog.this.c1 == o.REGISTER_START ? ChatLoginDialog.this.f1 : ChatLoginDialog.this.e1);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.s3();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class h implements View.OnClickListener {
        final /* synthetic */ qp1 m;

        h(qp1 qp1Var) {
            this.m = qp1Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.U0.a("MQL5 Signin Link Registration Click");
            ChatLoginDialog.this.a1.a(this.m, true);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class i implements DialogInterface.OnClickListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            EditText editText = ChatLoginDialog.this.e1.getEditText();
            if (editText != null) {
                sc3.h(ChatLoginDialog.this.N(), editText);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.t3();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
                if (new b2().b(trim).b) {
                    ChatLoginDialog.this.c4(trim, this.m, this.n);
                } else {
                    ChatLoginDialog.this.d1.setError(ChatLoginDialog.this.o0(hb2.b1));
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class l implements View.OnClickListener {
        final /* synthetic */ qp1 m;

        l(qp1 qp1Var) {
            this.m = qp1Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatLoginDialog.this.U0.a("MQL5 Register Link Signin Click");
            ChatLoginDialog.this.a1.a(this.m, false);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class m implements af2 {
        m() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            ChatLoginDialog.this.V0.a("Chat", "Unable to register account: Network error.");
            ChatLoginDialog.this.C3();
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(net.metaquotes.channels.h hVar) {
            if (ChatLoginDialog.this.y0()) {
                if (hVar instanceof h.a) {
                    ChatLoginDialog.this.V0.a("Chat", "Registration success.");
                    ChatLoginDialog.this.U0.a("MQL5 Register");
                    ChatLoginDialog chatLoginDialog = ChatLoginDialog.this;
                    chatLoginDialog.v3(chatLoginDialog.f1);
                    ChatLoginDialog chatLoginDialog2 = ChatLoginDialog.this;
                    chatLoginDialog2.v3(chatLoginDialog2.d1);
                    ChatLoginDialog.this.p3(o.REGISTER_SUCCESS);
                }
                if (hVar instanceof d.b) {
                    d.b bVar = (d.b) hVar;
                    String a = bVar.a();
                    if ("Email".equalsIgnoreCase(a)) {
                        ChatLoginDialog.this.g4(bVar.b());
                    }
                    if ("UserName".equalsIgnoreCase(a)) {
                        ChatLoginDialog.this.U0.a("MQL5 Register Invalid Login");
                        ChatLoginDialog.this.h4(bVar.b());
                    }
                }
                ChatLoginDialog.this.C3();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface n {
        void a();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private enum o {
        LOGIN_START,
        REGISTER_START,
        REGISTER_SUCCESS
    }

    private void A3(gz2 gz2Var) {
        String str;
        boolean z;
        String str2;
        String str3;
        try {
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) gz2Var.j(a6.class);
            if (googleSignInAccount != null) {
                str = googleSignInAccount.r0();
                str2 = googleSignInAccount.n0();
                str3 = new rj0().a(str2);
                z = !TextUtils.isEmpty(str);
            } else {
                str = null;
                z = false;
                str2 = null;
                str3 = null;
            }
            if (z) {
                S3(str3, str2, str);
            }
        } catch (a6 e2) {
            this.V0.a("Chat", "Google auth failed code=" + e2.b());
        }
    }

    private boolean B3() {
        return com.google.android.gms.common.a.m().g(N()) == 0;
    }

    private void E3() {
        this.e1.setErrorEnabled(false);
        this.e1.setError("");
    }

    private void G3() {
        l3(this.d1);
        l3(this.e1);
        l3(this.f1);
    }

    private void H3() {
        this.l1.setVisibility(0);
        com.google.android.gms.auth.api.signin.b a2 = com.google.android.gms.auth.api.signin.a.a(R1(), new GoogleSignInOptions.a(GoogleSignInOptions.x).d(o0(hb2.Y0)).b().a());
        this.r1 = a2;
        a2.s();
        u3(this.m1);
        this.m1.setOnClickListener(new View.OnClickListener() { // from class: tu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatLoginDialog.this.M3(view);
            }
        });
    }

    private void I3() {
        this.n1 = new f();
        if (this.R0.a()) {
            return;
        }
        this.d1.getViewTreeObserver().addOnGlobalLayoutListener(this.n1);
    }

    private void J3() {
        if (B3()) {
            H3();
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

    private boolean K3() {
        return !(L() != null ? r0.getBoolean("registration") : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L3(TextInputLayout textInputLayout, View view, boolean z) {
        V3(view, z);
        if (!TextUtils.isEmpty(textInputLayout.getEditText().getText().toString()) || z) {
            n3(textInputLayout);
        } else {
            m3(textInputLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        this.U0.a(K3() ? "MQL5 Signin Google Click" : "MQL5 Register Google Click");
        startActivityForResult(this.r1.q(), 9001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N3(ActivityResult activityResult) {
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
    public /* synthetic */ void O3(sj0 sj0Var, String str) {
        this.U0.a("MQL5 Register Invalid Email");
        h4(o0(hb2.c1));
        int i2 = d.a[sj0Var.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                g4(o0(hb2.Q0));
                return;
            }
            return;
        }
        this.V0.a("EmailValidator", "Domain for email " + str + " in black list");
        this.U0.b(new io0(this.b1.b(str)));
        g4(o0(hb2.n1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P3(b2.a aVar) {
        this.U0.a("MQL5 Register Invalid Login");
        h4(o0(hb2.c1));
        if (d.c[aVar.a.ordinal()] != 6) {
            return;
        }
        h4(o0(hb2.d1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        r3();
    }

    private void R3(String str, String str2) {
        m4();
        this.S0.r(new ay0(str, str2, this.x1));
    }

    private void S3(String str, String str2, String str3) {
        if (this.c1 == o.REGISTER_START) {
            s4(str, str2, str3);
        } else {
            R3(str2, str3);
        }
    }

    private void U3(boolean z) {
        TextInputLayout textInputLayout;
        EditText editText;
        if (z && !this.q1 && (textInputLayout = this.f1) != null && TextUtils.isEmpty(textInputLayout.getError()) && (editText = this.f1.getEditText()) != null && TextUtils.isEmpty(editText.getText())) {
            new qx0().a(R1(), this.s1, this.t1);
            this.q1 = true;
        }
        if (z && !K3()) {
            this.U0.a("MQL5 Register Email Focus");
        }
        TextInputLayout textInputLayout2 = this.f1;
        if (textInputLayout2 == null || z) {
            return;
        }
        v3(textInputLayout2);
    }

    private void V3(View view, boolean z) {
        int id = view.getId();
        if (id == ma2.U2) {
            X3(z);
        } else if (id == ma2.a2) {
            W3(z);
        } else if (id == ma2.V0) {
            U3(z);
        }
    }

    private void W3(boolean z) {
        if (z) {
            this.U0.a(K3() ? "MQL5 Signin Login Focus" : "MQL5 Register Login Focus");
        } else {
            v3(this.d1);
        }
    }

    private void X3(boolean z) {
        if (z && K3()) {
            this.U0.a("MQL5 Signin Password Focus");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y3() {
        if (y0()) {
            q3();
            this.U0.a("MQL5 Login");
            if (this.R0.a()) {
                this.Q0.c(this);
            }
            rr1.a aVar = new rr1.a();
            int i2 = ma2.E2;
            aVar.g(i2, true);
            this.Q0.b(ma2.s0, i2, null, aVar.a());
        }
    }

    private void Z3() {
        EditText editText = this.d1.getEditText();
        if (editText == null) {
            return;
        }
        final String trim = editText.getText().toString().trim();
        n nVar = null;
        if (trim.contains("@")) {
            final sj0 c2 = new tj0(this.b1).c(trim);
            if (c2 != sj0.VALID) {
                nVar = new n() { // from class: net.metaquotes.channels.n0
                    @Override // net.metaquotes.channels.ChatLoginDialog.n
                    public final void a() {
                        ChatLoginDialog.this.O3(c2, trim);
                    }
                };
            }
        } else {
            final b2.a b2 = new b2().b(trim);
            if (!b2.b) {
                nVar = new n() { // from class: net.metaquotes.channels.o0
                    @Override // net.metaquotes.channels.ChatLoginDialog.n
                    public final void a() {
                        ChatLoginDialog.this.P3(b2);
                    }
                };
            }
        }
        if (nVar != null) {
            nVar.a();
            return;
        }
        v3(this.d1);
        this.g1.setVisibility(4);
        EditText editText2 = this.e1.getEditText();
        if (editText2 == null) {
            return;
        }
        String obj = editText2.getText().toString();
        i2.a b3 = new i2().b(obj);
        if (!b3.a) {
            k4(b3.b);
        } else {
            E3();
            q4(trim, obj);
        }
    }

    private void a4() {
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
        if (new b2().b(trim).b) {
            v3(this.d1);
            this.g1.setVisibility(4);
            z = true;
        } else {
            this.U0.a("MQL5 Register Invalid Login");
            h4(o0(hb2.c1));
            z = false;
        }
        int i2 = d.a[new tj0(this.b1).c(obj).ordinal()];
        if (i2 == 1) {
            this.V0.a("EmailValidator", "Domain for email " + obj + " in black list");
            this.U0.b(new io0(this.b1.b(obj)));
            w3(this.f1);
            g4(o0(hb2.n1));
        } else if (i2 == 2 || i2 == 3 || i2 == 4) {
            this.U0.a("MQL5 Register Invalid Email");
            g4(o0(hb2.Q0));
        } else if (i2 == 5) {
            v3(this.f1);
            this.h1.setVisibility(4);
            z2 = true;
        }
        if (z && z2) {
            r4(trim, obj);
        }
    }

    private boolean b4(o oVar) {
        View s0 = s0();
        if (s0 == null) {
            return false;
        }
        f4(oVar);
        G3();
        Resources resources = s0.getResources();
        this.L0 = this.T0.getDefault().getLanguage();
        p4(resources);
        C3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c4(String str, String str2, String str3) {
        n4();
        this.S0.r(new fy0(str, str2, str3, this.w1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d4(TextInputLayout textInputLayout, String str) {
        EditText editText = textInputLayout.getEditText();
        if (editText == null) {
            return;
        }
        editText.setText(str);
        if (TextUtils.isEmpty(str)) {
            m3(textInputLayout);
        } else {
            n3(textInputLayout);
        }
    }

    private void e4(String str) {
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
    private void f4(net.metaquotes.channels.ChatLoginDialog.o r2) {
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
            int r2 = defpackage.hb2.x1
            r1.H2(r2)
            goto L18
        L13:
            int r2 = defpackage.hb2.m1
            r1.H2(r2)
        L18:
            r2 = 0
            r1.G2(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.ChatLoginDialog.f4(net.metaquotes.channels.ChatLoginDialog$o):void");
    }

    private void j4(Resources resources) {
        qp1 o2 = NavHostFragment.o2(this);
        sc3.g(this.p1, resources.getColor(t92.u), o0(hb2.r1), new l(o2), this.L0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3(View view) {
        try {
            View s0 = s0();
            if (s0 == null) {
                return;
            }
            View findViewById = s0.findViewById(ma2.d2);
            int z3 = z3(view);
            int height = (int) (s0.getHeight() * 0.6d);
            if (height == 0) {
                return;
            }
            if (this.n1 != null) {
                this.d1.getViewTreeObserver().removeOnGlobalLayoutListener(this.n1);
            }
            if (z3 > height) {
                View findViewById2 = s0.findViewById(ma2.e4);
                findViewById.setVisibility(8);
                findViewById2.setPadding(0, 0, 0, 0);
            }
        } catch (IllegalStateException | NullPointerException unused) {
        }
    }

    private void k4(m12 m12Var) {
        this.U0.a("MQL5 Signin Invalid Login Password");
        if (d.b[m12Var.ordinal()] != 1) {
            return;
        }
        i4(o0(hb2.B1));
    }

    private void l3(final TextInputLayout textInputLayout) {
        EditText editText;
        if (textInputLayout == null || (editText = textInputLayout.getEditText()) == null) {
            return;
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: vu
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ChatLoginDialog.this.L3(textInputLayout, view, z);
            }
        });
    }

    private void l4(String str) {
        this.h1.setVisibility(0);
        this.h1.setText(str);
    }

    private void m3(TextInputLayout textInputLayout) {
        if (textInputLayout == null) {
            return;
        }
        textInputLayout.setPadding(0, (int) nl1.b(0.0f), 0, 0);
    }

    private void n3(TextInputLayout textInputLayout) {
        if (textInputLayout == null) {
            return;
        }
        textInputLayout.setPadding(0, (int) nl1.b(6.0f), 0, 0);
    }

    private o o3(Bundle bundle) {
        return (bundle == null || !bundle.getBoolean("registration", true)) ? o.LOGIN_START : o.REGISTER_START;
    }

    private void o4(Resources resources) {
        qp1 o2 = NavHostFragment.o2(this);
        sc3.g(this.p1, resources.getColor(t92.u), o0(hb2.s1), new h(o2), this.L0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3(o oVar) {
        this.c1 = oVar;
        if (b4(oVar)) {
            int ordinal = oVar.ordinal();
            if (ordinal == 0) {
                t4();
            } else if (ordinal == 1) {
                u4();
            } else {
                if (ordinal != 2) {
                    return;
                }
                v4();
            }
        }
    }

    private void p4(Resources resources) {
        if (this.i1 != null) {
            int color = resources.getColor(t92.u);
            String string = resources.getString(hb2.t1);
            SpannableString spannableString = new SpannableString(string);
            int indexOf = string.indexOf("mql5.com");
            if (indexOf >= 0) {
                spannableString.setSpan(new ForegroundColorSpan(color), indexOf, indexOf + 8, 33);
            }
            this.i1.setText(spannableString);
            this.i1.setOnClickListener(new g());
        }
    }

    private void q3() {
        EditText editText;
        TextInputLayout textInputLayout = this.e1;
        if (textInputLayout == null || (editText = textInputLayout.getEditText()) == null) {
            return;
        }
        editText.setText((CharSequence) null);
    }

    private void q4(String str, String str2) {
        if (str == null || str2 == null) {
            this.U0.a("MQL5 Signin Error");
        } else {
            this.S0.r(new ru(str, str2, this.v1));
        }
    }

    private void r3() {
        this.U0.a("MQL5 Signin Click");
        Z3();
    }

    private void r4(String str, String str2) {
        this.W0.putString("email", str2);
        this.S0.r(new dz(str, str2, this.u1));
        n4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3() {
        ((cn1) this.Y0.get()).h(String.format("https://www.mql5.com/%s/", this.Z0.a(Locale.getDefault()))).g("login").e("mql5.com").f(H());
    }

    private void s4(String str, String str2, String str3) {
        this.h1.setVisibility(0);
        this.g1.setVisibility(8);
        this.o1.setVisibility(8);
        this.p1.setVisibility(8);
        this.e1.setVisibility(8);
        this.f1.setVisibility(8);
        this.m1.setVisibility(8);
        this.h1.setText(hb2.o1);
        EditText editText = this.d1.getEditText();
        if (editText != null) {
            editText.setText(str);
            if (TextUtils.isEmpty(str)) {
                m3(this.d1);
            } else {
                n3(this.d1);
            }
        }
        this.j1.setOnClickListener(new k(str2, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3() {
        this.U0.a("MQL5 Register Click");
        a4();
    }

    private void t4() {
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
        this.g1.setText(hb2.q1);
        this.h1.setText(hb2.p1);
        EditText editText = this.d1.getEditText();
        if (editText != null && TextUtils.isEmpty(editText.getText().toString())) {
            String C = this.S0.C();
            if (!TextUtils.isEmpty(C)) {
                editText.setText(C);
            }
        }
        View s0 = s0();
        if (s0 != null) {
            o4(s0.getResources());
        }
        J3();
        this.k1.setOnClickListener(new View.OnClickListener() { // from class: uu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatLoginDialog.this.Q3(view);
            }
        });
    }

    private void u3(SignInButton signInButton) {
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

    private void u4() {
        this.d1.setVisibility(0);
        this.f1.setVisibility(0);
        this.O0.setVisibility(0);
        this.p1.setVisibility(0);
        this.P0.setVisibility(4);
        this.e1.setVisibility(8);
        d4(this.f1, this.W0.getString("email", null));
        this.h1.setText(hb2.u1);
        View s0 = s0();
        if (s0 != null) {
            j4(s0.getResources());
        }
        J3();
        TextInputLayout textInputLayout = this.d1;
        if (textInputLayout != null && textInputLayout.getEditText() != null) {
            this.d1.getEditText().setText((CharSequence) null);
        }
        this.j1.setOnClickListener(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v3(TextInputLayout textInputLayout) {
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setTextColor(i0().getColor(t92.v));
            textInputLayout.setErrorEnabled(false);
            textInputLayout.setError("");
        }
    }

    private void v4() {
        Context context;
        View s0 = s0();
        if (s0 == null || (context = s0.getContext()) == null) {
            return;
        }
        t4();
        zh1 zh1Var = new zh1(context);
        zh1Var.R(hb2.w1);
        zh1Var.G(o0(hb2.v1));
        zh1Var.M(hb2.Q1, new i());
        zh1Var.w();
    }

    private void w3(TextInputLayout textInputLayout) {
        textInputLayout.setErrorEnabled(true);
        textInputLayout.setError(" ");
    }

    private int x3() {
        return i0().getColor(t92.x);
    }

    private String y3(net.metaquotes.channels.h hVar) {
        return hVar instanceof d.a ? o0(hb2.c) : hVar instanceof d.c ? o0(hb2.a) : o0(hb2.b);
    }

    private int z3(View view) {
        return view.getParent() == view.getRootView() ? view.getTop() : view.getTop() + z3((View) view.getParent());
    }

    public void C3() {
        D3();
        F3();
    }

    public void D3() {
        this.k1.setEnabled(true);
        this.P0.setVisibility(0);
        this.M0.setVisibility(4);
    }

    public void F3() {
        this.j1.setEnabled(true);
        this.O0.setVisibility(0);
        this.N0.setVisibility(4);
    }

    @Override // androidx.fragment.app.Fragment
    public void J0(int i2, int i3, Intent intent) {
        if (i2 == 9001) {
            A3(com.google.android.gms.auth.api.signin.a.b(intent));
        }
        super.J0(i2, i3, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.cloneInContext(new ContextThemeWrapper(N(), mb2.b)).inflate(za2.t, viewGroup, false);
    }

    public void T3(net.metaquotes.channels.d dVar) {
        this.U0.a(dVar instanceof d.a ? "MQL5 Signin Invalid Login Password" : K3() ? "MQL5 Signin Error" : "MQL5 Register Error");
        l4(y3(dVar));
        w3(this.d1);
        w3(this.e1);
        this.e1.requestFocus();
    }

    public void g4(String str) {
        w3(this.f1);
        e4(str);
        EditText editText = this.f1.getEditText();
        if (editText != null) {
            editText.setTextColor(x3());
            editText.requestFocus();
        }
    }

    public void h4(String str) {
        this.g1.setVisibility(0);
        this.g1.setText(str);
        w3(this.d1);
        EditText editText = this.d1.getEditText();
        if (editText != null) {
            editText.requestFocus();
            this.y1 = true;
        }
    }

    public void i4(String str) {
        this.h1.setText(str);
        w3(this.e1);
        EditText editText = this.e1.getEditText();
        if (editText != null) {
            editText.requestFocus();
            this.y1 = true;
        }
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        if (this.c1 == o.REGISTER_START) {
            H2(hb2.x1);
        } else {
            H2(hb2.m1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        this.S0.a1();
    }

    public void m4() {
        this.k1.setEnabled(false);
        this.P0.setVisibility(4);
        this.M0.setVisibility(0);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.k1 = view.findViewById(ma2.Z1);
        this.P0 = view.findViewById(ma2.c2);
        this.O0 = view.findViewById(ma2.t3);
        this.l1 = (LinearLayout) view.findViewById(ma2.p1);
        this.m1 = (SignInButton) view.findViewById(ma2.o1);
        this.j1 = view.findViewById(ma2.q3);
        this.i1 = (TextView) view.findViewById(ma2.w2);
        this.g1 = (TextView) view.findViewById(ma2.v1);
        this.h1 = (TextView) view.findViewById(ma2.V2);
        this.o1 = view.findViewById(ma2.x2);
        this.p1 = (TextView) view.findViewById(ma2.v2);
        this.d1 = (TextInputLayout) view.findViewById(ma2.Y1);
        this.f1 = (TextInputLayout) view.findViewById(ma2.U0);
        this.e1 = (TextInputLayout) view.findViewById(ma2.T2);
        this.M0 = view.findViewById(ma2.b2);
        this.N0 = view.findViewById(ma2.s3);
        p3(o3(L()));
        I3();
        Toolbar u2 = u2();
        if (u2 != null) {
            u2.setBackgroundResource(t92.w);
            u2.setTitleColor(t92.K);
        }
        this.s1 = F(new k3(), new a3() { // from class: su
            @Override // defpackage.a3
            public final void a(Object obj) {
                ChatLoginDialog.this.N3((ActivityResult) obj);
            }
        });
    }

    public void n4() {
        this.j1.setEnabled(false);
        this.O0.setVisibility(4);
        this.N0.setVisibility(0);
    }
}
