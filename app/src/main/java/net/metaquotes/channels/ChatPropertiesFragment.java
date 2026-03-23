package net.metaquotes.channels;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c12;
import defpackage.c21;
import defpackage.c22;
import defpackage.c61;
import defpackage.cl;
import defpackage.dx0;
import defpackage.fb;
import defpackage.fy;
import defpackage.gm1;
import defpackage.gn1;
import defpackage.j02;
import defpackage.jd0;
import defpackage.jl1;
import defpackage.kn;
import defpackage.kt2;
import defpackage.m42;
import defpackage.n31;
import defpackage.ns2;
import defpackage.o5;
import defpackage.oq1;
import defpackage.p12;
import defpackage.pq1;
import defpackage.px0;
import defpackage.r4;
import defpackage.rv0;
import defpackage.sb;
import defpackage.sc1;
import defpackage.sx0;
import defpackage.t92;
import defpackage.ti0;
import defpackage.tv1;
import defpackage.ty1;
import defpackage.u02;
import defpackage.ui1;
import defpackage.uo2;
import defpackage.uv1;
import defpackage.ux0;
import defpackage.v10;
import defpackage.vt;
import defpackage.wt;
import defpackage.wy;
import defpackage.x12;
import defpackage.xy2;
import defpackage.yp1;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import net.metaquotes.channels.ChatPropertiesFragment;
import net.metaquotes.channels.k2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatPropertiesFragment extends t1 implements View.OnClickListener {
    public static final int H1 = c12.f0 + 1;
    private static final Pattern I1 = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]{4,63}$");
    gn1 A1;
    n31 B1;
    sb C1;
    private fy G1;
    private long T0;
    private wy U0;
    private TextInput V0;
    private TextView W0;
    private EditText X0;
    private TextView Y0;
    private View Z0;
    private View a1;
    private EditText b1;
    private EditText c1;
    private LinearLayout d1;
    private TextView e1;
    private TextView f1;
    private ImageView g1;
    private TextView h1;
    private ProgressBar i1;
    private ValueField l1;
    private Button o1;
    private TextView p1;
    private h s1;
    d2 t1;
    tv1 u1;
    gm1 v1;
    t92 w1;
    r4 x1;
    kt2 y1;
    k2 z1;
    private MaterialCheckedView j1 = null;
    private MaterialCheckedView k1 = null;
    private MaterialCheckedView m1 = null;
    private Locale n1 = null;
    private Bitmap q1 = null;
    private h r1 = null;
    private final ty1 D1 = new a();
    private final ty1 E1 = new b();
    private final ty1 F1 = new c();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ty1 {
        a() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            new c21().a(ChatPropertiesFragment.this.H(), ChatPropertiesFragment.this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements ty1 {
        b() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            short s;
            ChatPropertiesFragment.this.n4(false);
            if (i == 0 || i == 2) {
                ChatPropertiesFragment.this.V3();
            } else if (i == 1) {
                if ((obj instanceof Long) && ((Long) obj).longValue() == ChatPropertiesFragment.this.T0) {
                    ChatPropertiesFragment.this.V3();
                }
                if (i2 == 30) {
                    ChatPropertiesFragment.this.n4(false);
                    ChatPropertiesFragment chatPropertiesFragment = ChatPropertiesFragment.this;
                    chatPropertiesFragment.v1.c(chatPropertiesFragment);
                }
            } else if (i == 26) {
                ChatPropertiesFragment.this.f4();
            } else if (i == 16 && i2 == -9 && (obj instanceof ChatUser)) {
                ChatUser chatUser = (ChatUser) obj;
                ChatPropertiesFragment chatPropertiesFragment2 = ChatPropertiesFragment.this;
                ChatDialog J = chatPropertiesFragment2.t1.J(chatPropertiesFragment2.T0);
                if (J == null || (s = J.type) == 1) {
                    return;
                } else {
                    ChatPropertiesFragment.this.N2(s == 2 ? ChatPropertiesFragment.this.p0(x12.A, chatUser.name) : ChatPropertiesFragment.this.p0(x12.p, chatUser.name));
                }
            }
            if (i == 13) {
                if (obj instanceof ChatDialog) {
                    ChatPropertiesFragment.this.X3((ChatDialog) obj);
                } else {
                    ChatPropertiesFragment.this.M2(x12.u);
                }
            }
            if (i == 14) {
                if (i2 < 0) {
                    ChatPropertiesFragment.this.o4(obj);
                } else {
                    ChatPropertiesFragment.this.U3();
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements ty1 {
        c() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            if (i == -13) {
                ChatPropertiesFragment.this.M2(x12.J);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements pq1 {
        d() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Integer num) {
            ChatPropertiesFragment.this.s3(num.intValue());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements pq1 {
        final /* synthetic */ ChatDialog a;

        e(ChatDialog chatDialog) {
            this.a = chatDialog;
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(ti0 ti0Var) {
            ChatPropertiesFragment.this.W3(ti0Var, this.a);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f implements DialogInterface.OnClickListener {
        final /* synthetic */ ChatDialog m;
        final /* synthetic */ ChatUser n;

        f(ChatDialog chatDialog, ChatUser chatUser) {
            this.m = chatDialog;
            this.n = chatUser;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            int i2;
            if (i == 4) {
                ChatPropertiesFragment.this.t1.G(this.m, this.n);
                dialogInterface.dismiss();
                return;
            }
            if (i == 0 && !this.m.hasPermissionAdmin()) {
                dialogInterface.dismiss();
                return;
            }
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
            dialogInterface.dismiss();
            ChatPropertiesFragment.this.t1.p(this.m, this.n, i2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == 0) {
                vt.c(ChatPropertiesFragment.this, ChatPropertiesFragment.H1);
            } else if (i == 1) {
                vt.a(ChatPropertiesFragment.this, ChatPropertiesFragment.H1);
            } else {
                if (i != 2) {
                    return;
                }
                ChatPropertiesFragment.this.Z3();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class h {
        private final String a;
        private final String b;
        private final String c;
        private final boolean d;
        private final boolean e;
        private Locale f;
        private final boolean g;
        private Bitmap h;

        h(String str, String str2, String str3, boolean z, boolean z2, Locale locale, boolean z3, Bitmap bitmap) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = z;
            this.e = z2;
            this.f = locale;
            this.g = z3;
            this.h = bitmap;
        }

        public Bitmap d() {
            return this.h;
        }

        public String e() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                h hVar = (h) obj;
                if (this.d == hVar.d && this.e == hVar.e && this.g == hVar.g && Objects.equals(this.a, hVar.a) && (((TextUtils.isEmpty(this.b) && TextUtils.isEmpty(hVar.b)) || Objects.equals(this.b, hVar.b)) && (((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(hVar.c)) || Objects.equals(this.c, hVar.c)) && Objects.equals(this.f, hVar.f) && Objects.equals(this.h, hVar.h)))) {
                    return true;
                }
            }
            return false;
        }

        public String f() {
            return this.c;
        }

        public String g() {
            return this.a;
        }

        public boolean h() {
            return this.d;
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.e), this.f, Boolean.valueOf(this.g), this.h);
        }

        public boolean i() {
            return this.e;
        }

        public void j(Bitmap bitmap) {
            this.h = bitmap;
        }

        public void k(Locale locale) {
            this.f = locale;
        }
    }

    private void A3(View view) {
        this.Z0 = view.findViewById(c12.i);
        this.V0 = (TextInput) view.findViewById(c12.w1);
        this.W0 = (TextView) view.findViewById(c12.x1);
        this.X0 = (EditText) view.findViewById(c12.I0);
        this.Y0 = (TextView) view.findViewById(c12.J0);
        this.b1 = (EditText) view.findViewById(c12.X1);
        this.c1 = (EditText) view.findViewById(c12.M1);
        this.d1 = (LinearLayout) view.findViewById(c12.L1);
        this.e1 = (TextView) view.findViewById(c12.N1);
        this.f1 = (TextView) view.findViewById(c12.Y1);
        this.j1 = (MaterialCheckedView) view.findViewById(c12.W1);
        this.k1 = (MaterialCheckedView) view.findViewById(c12.g3);
        this.l1 = (ValueField) view.findViewById(c12.Q1);
        this.m1 = (MaterialCheckedView) view.findViewById(c12.E2);
        this.p1 = (TextView) view.findViewById(c12.k2);
        this.h1 = (TextView) view.findViewById(c12.o);
        this.g1 = (ImageView) view.findViewById(c12.m);
        this.i1 = (ProgressBar) view.findViewById(c12.n);
        TextInput textInput = this.V0;
        if (textInput != null) {
            textInput.c(new px0() { // from class: xx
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
                    ChatPropertiesFragment.this.G3(str);
                }
            });
            this.V0.setEnabled(false);
        }
        EditText editText = this.X0;
        if (editText != null) {
            editText.setEnabled(false);
            this.X0.addTextChangedListener(new px0() { // from class: yx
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
                    ChatPropertiesFragment.this.H3(str);
                }
            });
        }
        this.b1.addTextChangedListener(new px0() { // from class: zx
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
                ChatPropertiesFragment.this.I3(str);
            }
        });
        MaterialCheckedView materialCheckedView = this.j1;
        if (materialCheckedView != null) {
            materialCheckedView.setVisibility(8);
            this.j1.setOnClickListener(new View.OnClickListener() { // from class: ay
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatPropertiesFragment.this.J3(view2);
                }
            });
        }
        MaterialCheckedView materialCheckedView2 = this.k1;
        if (materialCheckedView2 != null) {
            materialCheckedView2.setVisibility(8);
            this.k1.setOnClickListener(new View.OnClickListener() { // from class: cy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatPropertiesFragment.this.K3(view2);
                }
            });
        }
        MaterialCheckedView materialCheckedView3 = this.m1;
        if (materialCheckedView3 != null) {
            materialCheckedView3.setOnClickListener(new View.OnClickListener() { // from class: dy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatPropertiesFragment.this.L3(view2);
                }
            });
        }
        ValueField valueField = this.l1;
        if (valueField != null) {
            valueField.setVisibility(8);
            this.l1.setOnClickListener(this);
        }
        EditText editText2 = this.b1;
        if (editText2 != null) {
            editText2.setEnabled(false);
        }
        TextView textView = this.p1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.g1;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        EditText editText3 = this.c1;
        if (editText3 != null) {
            editText3.addTextChangedListener(new px0() { // from class: ox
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
                    ChatPropertiesFragment.this.M3(str);
                }
            });
            view.findViewById(c12.O1).setOnClickListener(new View.OnClickListener() { // from class: px
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatPropertiesFragment.this.N3(view2);
                }
            });
        }
    }

    private boolean B3() {
        MaterialCheckedView materialCheckedView = this.j1;
        return materialCheckedView != null && materialCheckedView.isChecked();
    }

    private boolean D3() {
        ChatDialog J = this.t1.J(this.T0);
        if (J == null) {
            return false;
        }
        return (J.type == 1 || !J.hasPermissionAdmin() || J.isClosed()) ? this.s1.g != new h(x3(), u3(), v3(), B3(), E3(), this.n1, C3(), this.q1).g : !this.s1.equals(r2);
    }

    private boolean E3() {
        MaterialCheckedView materialCheckedView = this.k1;
        return materialCheckedView != null && materialCheckedView.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(ChatUser chatUser, dx0 dx0Var, Boolean bool) {
        n4(false);
        uo2.a(this.W0, Integer.valueOf(this.C1.c(chatUser) ? u02.u : 0));
        if (!bool.booleanValue()) {
            M2(x12.L);
        }
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3(String str) {
        q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H3(String str) {
        q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I3(String str) {
        q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        Y3(this.k1.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M3(String str) {
        z3();
        q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        if (TextUtils.isEmpty(this.c1.getText())) {
            return;
        }
        xy2.f(N(), "https://www.mql5.com/en/channels/" + this.c1.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O3(Bitmap bitmap) {
        c4(bitmap, x3(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        i4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q3(ChatUser chatUser, DialogInterface dialogInterface, int i) {
        p3(chatUser, true);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R3(ChatDialog chatDialog) {
        this.v1.d(c12.v0, c12.J2, null);
        this.t1.F(chatDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S3(ChatUser chatUser, final ChatDialog chatDialog, DialogInterface dialogInterface, int i) {
        q3(chatUser, true, new dx0() { // from class: tx
            @Override // defpackage.dx0
            public final void a() {
                ChatPropertiesFragment.this.R3(chatDialog);
            }
        });
        dialogInterface.dismiss();
    }

    private void T3(int i, Bundle bundle) {
        NavHostFragment.o2(this).K(i, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U3() {
        t3();
        this.v1.d(c12.v0, c12.J2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V3() {
        this.U0.X(this.T0);
        e4();
        new c21().a(H(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W3(ti0 ti0Var, ChatDialog chatDialog) {
        n4(true);
        if (ti0Var.c() == x12.Z) {
            this.t1.x(this.T0);
            return;
        }
        if (ti0Var.c() == x12.s) {
            this.t1.w(this.T0);
            return;
        }
        if (ti0Var.c() == x12.x || ti0Var.c() == x12.S1 || ti0Var.c() == x12.F) {
            if (chatDialog.type != 1) {
                this.x1.b(new c61().a(chatDialog.type));
            }
            this.t1.F(chatDialog);
            return;
        }
        int c2 = ti0Var.c();
        int i = x12.l;
        if (c2 != i && ti0Var.c() != x12.t0) {
            if (ti0Var.c() == x12.D0) {
                k4(this.t1.l1(chatDialog.titleUser));
            }
        } else {
            ChatUser l1 = this.t1.l1(chatDialog.titleUser);
            if (ti0Var.c() == i) {
                j4(l1, chatDialog);
            } else {
                p3(l1, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X3(ChatDialog chatDialog) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        jl1.a aVar = new jl1.a();
        if (this.w1.a()) {
            n2();
        } else {
            aVar.g(c12.J2, false);
        }
        this.v1.b(this.w1.a() ? c12.z0 : c12.v0, c12.M2, bundle, aVar.a());
    }

    private void Y3(boolean z) {
        if (this.h1 != null) {
            this.h1.setText(m42.b(i0(), "", z));
        }
        ChatDialog J = this.t1.J(this.T0);
        if (this.d1 != null && J != null && J.type == 3 && J.hasPermissionAdmin() && !J.isClosed()) {
            this.d1.setVisibility(z ? 0 : 8);
        }
        q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z3() {
        c4(null, x3(), false);
        q4();
    }

    private boolean a4() {
        ChatDialog J = this.t1.J(this.T0);
        if (J == null || J.type == 1 || !J.hasPermissionAdmin() || J.isClosed()) {
            return false;
        }
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        if (resources == null) {
            return false;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(H);
        builder.setItems(this.r1.d() == null ? new CharSequence[]{resources.getString(x12.P0), resources.getString(x12.O0)} : new CharSequence[]{resources.getString(x12.P0), resources.getString(x12.O0), resources.getString(x12.H1)}, new g());
        builder.show();
        return true;
    }

    private void b4(Locale locale) {
        this.z1.a(this, NavHostFragment.o2(this), locale, new k2.a() { // from class: ux
            @Override // net.metaquotes.channels.k2.a
            public final void a(Locale locale2) {
                ChatPropertiesFragment.this.d4(locale2);
            }
        });
    }

    private void c4(Bitmap bitmap, String str, boolean z) {
        this.q1 = bitmap;
        h hVar = this.r1;
        if (hVar != null) {
            hVar.j(bitmap);
        }
        if (this.g1 != null) {
            fb fbVar = new fb(N(), ns2.b(str), str, bitmap);
            fbVar.b();
            this.g1.setImageDrawable(fbVar);
            this.g1.setVisibility(z ? 4 : 0);
        }
        ProgressBar progressBar = this.i1;
        if (progressBar != null) {
            progressBar.setVisibility(z ? 0 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d4(Locale locale) {
        this.n1 = locale;
        h hVar = this.r1;
        if (hVar != null) {
            hVar.k(locale);
        }
        if (this.l1 == null) {
            return;
        }
        if (this.n1 == null) {
            this.n1 = this.y1.getDefault();
        }
        this.l1.setText(this.y1.d(this.n1, Locale.ENGLISH));
        q4();
    }

    private void e4() {
        int i;
        String str;
        ChatDialog J = this.t1.J(this.T0);
        if (J == null) {
            return;
        }
        boolean z = J.hasPermissionAdmin() && !J.isClosed();
        TextInput textInput = this.V0;
        if (textInput != null) {
            if (!z || J.type == 1) {
                textInput.setEnabled(false);
                this.V0.setVisibility(8);
            } else {
                textInput.setEnabled(true);
                this.V0.setVisibility(0);
                short s = J.type;
                this.V0.setLeftHint(m42.a(i0(), s != 2 ? s != 3 ? x12.z1 : x12.f : x12.Z0, true));
            }
        }
        if (this.W0 != null) {
            if (J.type == 1) {
                str = jd0.a(J);
                i = 0;
            } else {
                i = (z || TextUtils.isEmpty(J.name)) ? 8 : 0;
                str = J.name;
            }
            this.W0.setVisibility(i);
            this.W0.setText(str);
        }
        if (this.X0 != null) {
            if (z && J.isDescriptionEnable()) {
                this.X0.setEnabled(true);
                this.X0.setVisibility(0);
            } else {
                this.X0.setEnabled(false);
                this.X0.setVisibility(8);
            }
        }
        if (this.Y0 != null) {
            if (z || TextUtils.isEmpty(J.description)) {
                this.Y0.setVisibility(8);
            } else {
                this.Y0.setVisibility(0);
            }
            this.Y0.setText(J.description);
        }
        if (this.b1 != null) {
            if (z && J.isLinksEnable()) {
                this.b1.setEnabled(true);
                this.b1.setVisibility(0);
            } else {
                this.b1.setEnabled(false);
                this.b1.setVisibility(8);
            }
        }
        if (this.f1 != null) {
            if (!z || TextUtils.isEmpty(J.links)) {
                this.f1.setVisibility(0);
            } else {
                this.f1.setVisibility(8);
            }
            this.f1.setText(J.links);
        }
        short s2 = J.type;
        boolean z2 = s2 == 3 || s2 == 2;
        MaterialCheckedView materialCheckedView = this.k1;
        if (materialCheckedView != null) {
            materialCheckedView.setVisibility(z && z2 ? 0 : 8);
        }
        ValueField valueField = this.l1;
        if (valueField != null) {
            valueField.setVisibility(z && z2 ? 0 : 8);
        }
        MaterialCheckedView materialCheckedView2 = this.j1;
        if (materialCheckedView2 != null) {
            materialCheckedView2.setVisibility((z && J.type == 2) ? 0 : 8);
        }
        TextView textView = this.p1;
        if (textView != null) {
            textView.setVisibility((z && z2) ? 0 : 8);
        }
        short s3 = J.type;
        if (s3 == 2) {
            if (J.isLimited()) {
                K2(x12.I);
                return;
            } else {
                K2(x12.v0);
                return;
            }
        }
        if (s3 != 3) {
            L2(jd0.a(J));
        } else if (J.isPublic()) {
            K2(x12.W);
        } else {
            K2(x12.V);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f4() {
        MaterialCheckedView materialCheckedView;
        ChatDialog J = this.t1.J(this.T0);
        if (J == null || (materialCheckedView = this.m1) == null) {
            return;
        }
        materialCheckedView.setChecked(J.isMuted());
        this.m1.setVisibility((J.isHidden() && J.type == 3) ? 8 : 0);
    }

    private void g4() {
        if (this.T0 == 0) {
            this.T0 = new cl(L()).e();
        }
        ChatDialog J = this.t1.J(this.T0);
        if (J == null) {
            t3();
            return;
        }
        if (this.r1 == null) {
            this.r1 = y3(J);
        }
        if (this.s1 == null) {
            this.s1 = this.r1;
        }
        int i = 8;
        this.Z0.setVisibility(J.type != 1 && J.canInviteUser() && this.A1.a() ? 0 : 8);
        this.Z0.setOnClickListener(new View.OnClickListener() { // from class: vx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPropertiesFragment.this.P3(view);
            }
        });
        this.h1.setVisibility(8);
        LinearLayout linearLayout = this.d1;
        if (J.type == 3 && J.hasPermissionAdmin() && !J.isClosed()) {
            i = 0;
        }
        linearLayout.setVisibility(i);
        if (!TextUtils.isEmpty(J.inviteLink)) {
            this.c1.setText(J.inviteLink);
        }
        boolean c2 = this.C1.c(this.t1.l1(J.titleUser));
        uo2.a(this.W0, Integer.valueOf(c2 ? u02.u : 0));
        if (!c2) {
            uo2.a(this.W0, Integer.valueOf(J.isVerified() ? u02.T : 0));
        }
        h4(this.r1);
    }

    private void h4(h hVar) {
        TextInput textInput = this.V0;
        if (textInput != null) {
            textInput.setText(hVar.g());
            this.V0.setRightHint(hVar.g());
        }
        EditText editText = this.X0;
        if (editText != null) {
            editText.setText(hVar.e());
        }
        TextView textView = this.W0;
        if (textView != null) {
            textView.setText(hVar.g());
        }
        TextView textView2 = this.Y0;
        if (textView2 != null) {
            textView2.setText(hVar.e());
        }
        TextView textView3 = this.f1;
        if (textView3 != null) {
            textView3.setText(hVar.f());
        }
        EditText editText2 = this.b1;
        if (editText2 != null) {
            editText2.setText(hVar.f());
        }
        MaterialCheckedView materialCheckedView = this.k1;
        if (materialCheckedView != null) {
            materialCheckedView.setChecked(hVar.i());
            Y3(this.k1.isChecked());
        }
        MaterialCheckedView materialCheckedView2 = this.j1;
        if (materialCheckedView2 != null) {
            materialCheckedView2.setChecked(hVar.h());
        }
        if (this.G1.m().f() == null) {
            this.G1.o(hVar.h);
        }
        d4(hVar.f);
        this.U0.n();
        q4();
    }

    private void i4() {
        FragmentActivity H = H();
        View s0 = s0();
        if (H == null || s0 == null) {
            return;
        }
        View s02 = s0();
        net.metaquotes.channels.b bVar = new net.metaquotes.channels.b(H, this.t1, this.T0);
        int P = this.t1.P(this.T0);
        ArrayList arrayList = new ArrayList(P);
        for (int i = 0; i < P; i++) {
            ChatUser O = this.t1.O(this.T0, i, null);
            if (O != null) {
                arrayList.add(O);
            }
        }
        bVar.b(arrayList);
        if (s02 != null) {
            this.u1.a(bVar, s02, s02.getWidth() + bVar.getWidth(), -s02.getHeight());
        }
    }

    private void j4(final ChatUser chatUser, final ChatDialog chatDialog) {
        n4(false);
        new sc1(R1(), c22.b).p(p0(x12.n, chatUser.name)).B(x12.l, new DialogInterface.OnClickListener() { // from class: qx
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatPropertiesFragment.this.Q3(chatUser, dialogInterface, i);
            }
        }).l(x12.m, new DialogInterface.OnClickListener() { // from class: rx
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatPropertiesFragment.this.S3(chatUser, chatDialog, dialogInterface, i);
            }
        }).q();
    }

    private void k4(ChatUser chatUser) {
        n4(false);
        if (chatUser == null) {
            return;
        }
        kn l3 = new kn().l3(chatUser);
        l3.B2(M(), l3.q0());
    }

    private void l4() {
        FragmentActivity H = H();
        ChatDialog J = this.t1.J(this.T0);
        if (H == null || J == null) {
            return;
        }
        List w3 = w3();
        int i = c12.q2;
        View findViewById = H.findViewById(i);
        if (findViewById == null && s0() != null && s0().getRootView() != null) {
            findViewById = s0().getRootView().findViewById(i);
        }
        this.u1.b(new uv1(H).f(w3).g(new e(J)), findViewById);
    }

    private void m4() {
        o5.v(this.e1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n4(boolean z) {
        if (z) {
            o5.j(this.a1, 50);
        } else {
            o5.h(this.a1, 50);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o4(Object obj) {
        String str = obj instanceof ChatDialog ? ((ChatDialog) obj).name : "??";
        final ux0 C2 = new ux0().C2(u02.q, j02.u);
        C2.D2(p0(x12.E, str)).E2(o0(x12.A1), new View.OnClickListener() { // from class: wx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ux0.this.n2();
            }
        });
        C2.B2(c0(), null);
    }

    private void p3(ChatUser chatUser, boolean z) {
        q3(chatUser, z, null);
    }

    private void p4() {
        ChatDialog J = this.t1.J(this.T0);
        if (J == null) {
            return;
        }
        if (this.m1 != null && J.isMuted() != this.m1.isChecked()) {
            this.t1.L(J, this.m1.isChecked());
        }
        if (!J.hasPermissionAdmin() || J.isClosed()) {
            return;
        }
        boolean isPublic = J.isPublic();
        boolean isLimited = J.isLimited();
        EditText editText = this.b1;
        String obj = editText == null ? J.links : editText.getText().toString();
        short s = J.type;
        boolean z = s == 3 || s == 2;
        MaterialCheckedView materialCheckedView = this.k1;
        if (materialCheckedView != null && z) {
            isPublic = materialCheckedView.isChecked();
        }
        boolean z2 = isPublic;
        MaterialCheckedView materialCheckedView2 = this.j1;
        if (materialCheckedView2 != null && z) {
            isLimited = materialCheckedView2.isChecked();
        }
        boolean z3 = isLimited;
        String x3 = x3();
        String u3 = u3();
        int a2 = wt.a(this.n1);
        String str = J.inviteLink;
        if (this.c1 != null && z2 && J.type == 3 && J.hasPermissionAdmin() && !J.isClosed() && !TextUtils.isEmpty(this.c1.getText()) && !I1.matcher(this.c1.getText()).matches()) {
            m4();
            return;
        }
        n4(true);
        EditText editText2 = this.c1;
        if (editText2 != null) {
            str = z2 ? editText2.getText().toString() : "";
        }
        z3();
        this.t1.c1(this.T0, this.q1);
        this.t1.y(this.T0, x3, z2, z3, false, u3, obj, str, a2);
    }

    private void q3(final ChatUser chatUser, boolean z, final dx0 dx0Var) {
        this.C1.d(chatUser, z, new sx0() { // from class: sx
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatPropertiesFragment.this.F3(chatUser, dx0Var, (Boolean) obj);
            }
        });
    }

    private void q4() {
        Button button = this.o1;
        if (button != null) {
            button.setEnabled(r3());
            this.o1.setVisibility(D3() ? 0 : 8);
        }
    }

    private boolean r3() {
        return this.V0.getVisibility() == 8 || x3().length() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3(int i) {
        FragmentActivity H = H();
        int[] iArr = new int[1];
        ChatUser O = this.t1.O(this.T0, i, iArr);
        ChatDialog J = this.t1.J(this.T0);
        if (J == null || !J.hasPermissionModerator()) {
            if (O == null || O.id == this.t1.D() || J == null || J.type == 1) {
                return;
            }
            this.t1.R0(O);
            return;
        }
        if (O == null || O.id == this.t1.D() || H == null || !J.hasPermissionModerator()) {
            return;
        }
        if ((iArr[0] & 4) == 0 || J.hasPermissionAdmin()) {
            if ((iArr[0] & 2) == 0 || J.hasPermissionAdmin()) {
                AlertDialog.Builder builder = new AlertDialog.Builder(H);
                int i2 = iArr[0];
                builder.setTitle(x12.T).setSingleChoiceItems(new CharSequence[]{H.getString(x12.g), H.getString(x12.Q), H.getString(x12.B0), H.getString(x12.X), H.getString(x12.Y)}, i2 != 1 ? i2 != 3 ? i2 != 7 ? 3 : 0 : 1 : 2, new f(J, O));
                builder.setNegativeButton(x12.d, (DialogInterface.OnClickListener) null);
                builder.create().show();
            }
        }
    }

    private void t3() {
        if (this.w1.a()) {
            this.v1.c(this);
        } else {
            this.v1.e();
        }
    }

    private String u3() {
        EditText editText = this.X0;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    private String v3() {
        EditText editText = this.b1;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    private List w3() {
        ArrayList arrayList = new ArrayList();
        ChatDialog J = this.t1.J(this.T0);
        if (J == null) {
            return arrayList;
        }
        ChatUser l1 = this.t1.l1(J.titleUser);
        boolean z = J.type == 1;
        boolean hasPermissionAdmin = J.hasPermissionAdmin();
        boolean isClosed = J.isClosed();
        boolean z2 = J.type == 3;
        int i = this.C1.c(l1) ? x12.t0 : x12.l;
        if (z) {
            if (!J.isMql5SystemUser()) {
                int i2 = j02.A;
                arrayList.add(new ti0(i, i2));
                arrayList.add(new ti0(x12.D0, i2));
            }
            arrayList.add(new ti0(x12.x, j02.A));
            return arrayList;
        }
        if (hasPermissionAdmin) {
            if (isClosed) {
                arrayList.add(new ti0(x12.Z));
            } else {
                arrayList.add(new ti0(x12.s));
            }
            arrayList.add(new ti0(x12.F, j02.A));
            return arrayList;
        }
        if (z2) {
            arrayList.add(new ti0(x12.S1, j02.A));
            return arrayList;
        }
        arrayList.add(new ti0(x12.F, j02.A));
        return arrayList;
    }

    private String x3() {
        TextInput textInput = this.V0;
        return textInput == null ? "" : textInput.getText().toString().trim();
    }

    private h y3(ChatDialog chatDialog) {
        return new h(chatDialog.name, chatDialog.description, chatDialog.links, chatDialog.isLimited(), chatDialog.isPublic(), wt.c(chatDialog.language), chatDialog.isMuted(), this.t1.Y(chatDialog, true));
    }

    private void z3() {
        o5.p(this.e1);
    }

    public boolean C3() {
        MaterialCheckedView materialCheckedView = this.m1;
        return materialCheckedView != null && materialCheckedView.isChecked();
    }

    @Override // androidx.fragment.app.Fragment
    public void J0(int i, int i2, Intent intent) {
        super.J0(i, i2, intent);
        if (i2 == -1 && i == H1 && intent != null) {
            try {
                Uri data = intent.getData();
                Bitmap s = d2.s(H(), data);
                if (s != null) {
                    this.G1.o(s);
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("VIEW_MODEL_CLASS", fy.class);
                    bundle.putInt("NAV_BACK_STACK", c12.d0);
                    T3(c12.Q2, bundle);
                    return;
                }
                this.B1.a("Chat", "unable to read avatar image from \"" + data + "\"");
            } catch (OutOfMemoryError unused) {
                this.B1.a("Chat", "unable to process avatar image: out of memory");
                System.gc();
                if (H() != null) {
                    M2(x12.i);
                }
            }
        }
    }

    @Override // net.metaquotes.channels.i
    public void J2(Menu menu, MenuInflater menuInflater) {
        ChatDialog J = this.t1.J(this.T0);
        if (J == null || J.isPreSubscribe()) {
            return;
        }
        MenuItem add = menu.add(0, c12.q2, 0, x12.i1);
        add.setIcon(new v10(N()).c(u02.y));
        add.setEnabled(true);
        add.setShowAsAction(2);
        View actionView = add.getActionView();
        if (actionView != null) {
            actionView.setContentDescription(i0().getString(x12.H0));
        }
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.v, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() != c12.q2) {
            return super.c1(menuItem);
        }
        l4();
        return true;
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        g4();
        this.t1.N(this.T0);
        Publisher.subscribe(1041, this.F1);
        Publisher.subscribe(1020, this.E1);
        Publisher.subscribe(1030, this.D1);
        e4();
        f4();
        new c21().a(H(), this);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        this.r1 = new h(x3(), u3(), v3(), B3(), E3(), this.n1, C3(), this.q1);
        Publisher.unsubscribe(1030, this.D1);
        Publisher.unsubscribe(1020, this.E1);
        Publisher.unsubscribe(1041, this.F1);
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        ui1 s = NavHostFragment.o2(this).s(c12.d0);
        this.G1 = (fy) new androidx.lifecycle.f0(s, rv0.a(R1(), s)).b(fy.class);
        View inflate = LayoutInflater.from(view.getContext()).inflate(p12.O, (ViewGroup) view, false);
        A3(inflate);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(c12.o3);
        recyclerView.h(new androidx.recyclerview.widget.f(view.getContext(), 1));
        wy wyVar = new wy(N(), this.t1);
        this.U0 = wyVar;
        wyVar.P(inflate);
        this.U0.W(new d());
        recyclerView.setAdapter(this.U0);
        this.a1 = view.findViewById(c12.b2);
        Button button = (Button) view.findViewById(c12.R3);
        this.o1 = button;
        button.setOnClickListener(this);
        this.G1.m().j(t0(), new yp1() { // from class: nx
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatPropertiesFragment.this.O3((Bitmap) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == c12.m) {
            a4();
            return;
        }
        if (id == c12.f) {
            t3();
        } else if (id == c12.Q1) {
            b4(this.n1);
        } else if (id == c12.R3) {
            p4();
        }
    }
}
