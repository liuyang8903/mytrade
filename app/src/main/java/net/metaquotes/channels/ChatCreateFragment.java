package net.metaquotes.channels;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import com.google.android.material.tabs.TabLayout;
import defpackage.af2;
import defpackage.b21;
import defpackage.du;
import defpackage.e82;
import defpackage.ea2;
import defpackage.fp;
import defpackage.ge2;
import defpackage.h81;
import defpackage.hb2;
import defpackage.jb;
import defpackage.m11;
import defpackage.ma2;
import defpackage.nu;
import defpackage.of;
import defpackage.p11;
import defpackage.p5;
import defpackage.rr1;
import defpackage.s63;
import defpackage.sc3;
import defpackage.ss1;
import defpackage.wk2;
import defpackage.wn;
import defpackage.z11;
import defpackage.za2;
import defpackage.zh1;
import defpackage.zx1;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import net.metaquotes.channels.ChatCreateFragment;
import net.metaquotes.channels.ChatSearchView;
import net.metaquotes.channels.k2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatCreateFragment extends k1 implements AdapterView.OnItemClickListener, ChatSearchView.b, View.OnClickListener {
    public static final int t1 = ma2.f0 + 1;
    private static final Pattern u1 = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]{4,63}$");
    ss1 L0;
    m11 M0;
    private fp N0;
    private ChatSearchView U0;
    private View V0;
    private View W0;
    private View X0;
    private View Y0;
    private ImageView Z0;
    private EditText a1;
    private EditText b1;
    private EditText c1;
    private EditText d1;
    private LinearLayout e1;
    private TextView f1;
    private MaterialCheckedView g1;
    private MaterialCheckedView h1;
    private ValueField j1;
    private EditText l1;
    private ImageView m1;
    e2 o1;
    h81 p1;
    s63 q1;
    k2 r1;
    private final e82 O0 = new e82() { // from class: ro
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            ChatCreateFragment.this.y3(i, i2, obj);
        }
    };
    private final TextWatcher P0 = new a();
    private final TextWatcher Q0 = new b();
    private Bitmap R0 = null;
    private boolean S0 = false;
    private final Runnable T0 = new Runnable() { // from class: so
        @Override // java.lang.Runnable
        public final void run() {
            ChatCreateFragment.this.z3();
        }
    };
    private int i1 = 0;
    private Locale k1 = null;
    private Map n1 = new HashMap();
    private final af2 s1 = new c();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements af2 {
        c() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            if (ChatCreateFragment.this.U0 != null) {
                ChatCreateFragment.this.U0.e(new ArrayList());
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (ChatCreateFragment.this.U0 != null) {
                ChatCreateFragment.this.U0.e(list);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class d {
        private String a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private boolean f;
        private Locale g;

        public d(String str, String str2, String str3, String str4, boolean z, boolean z2, Locale locale) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = z;
            this.f = z2;
            this.g = locale;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3(String str) {
        J3(str, ma2.u0);
        w2(this.m1, TextUtils.isEmpty(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        this.l1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        this.e1.setVisibility((this.h1.isChecked() && this.i1 == 2) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            nu.c(this, t1);
        } else if (i == 1) {
            nu.b(this, t1, "image/*");
        } else {
            if (i != 2) {
                return;
            }
            K3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(Locale locale) {
        this.k1 = locale;
        S3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(int i) {
        MaterialCheckedView materialCheckedView;
        this.e1.setVisibility((i == 2 && (materialCheckedView = this.h1) != null && materialCheckedView.isChecked()) ? 0 : 8);
    }

    private void G3(int i, Bundle bundle) {
        NavHostFragment.o2(this).K(i, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H3(Bitmap bitmap) {
        this.R0 = bitmap;
        t3();
        P3(this.Y0, k3());
    }

    private void I3(ChatDialog chatDialog) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        rr1.a aVar = new rr1.a();
        if (this.y0.a()) {
            this.L0.c(this);
        } else {
            aVar.g(this.M0.b(), false);
        }
        this.L0.b(this.y0.a() ? ma2.w0 : ma2.s0, ma2.H2, bundle, aVar.a());
    }

    private void J3(String str, int i) {
        if (str != null) {
            str = str.trim();
        }
        if (str != null && str.length() >= 3) {
            this.o1.r(new wk2(str, this.s1));
        } else if (!TextUtils.isEmpty(str) && i == ma2.u0) {
            d(null);
        }
    }

    private void K3() {
        this.N0.h(null);
        t3();
        P3(this.Y0, k3());
    }

    private void L3() {
        d dVar = (d) this.n1.get(Integer.valueOf(this.i1));
        this.a1.setText(dVar != null ? dVar.a : "");
        this.b1.setText(dVar != null ? dVar.b : "");
        this.c1.setText(dVar != null ? dVar.c : "");
        boolean z = false;
        this.g1.setChecked(dVar != null && dVar.e);
        MaterialCheckedView materialCheckedView = this.h1;
        if (dVar != null && dVar.f) {
            z = true;
        }
        materialCheckedView.setChecked(z);
        this.d1.setText(dVar != null ? dVar.d : "");
        this.k1 = dVar != null ? dVar.g : null;
        S3();
        P3(this.Y0, k3());
    }

    private void M3() {
        this.n1.put(Integer.valueOf(this.i1), new d(this.a1.getText().toString(), m3(), this.c1.getText().toString(), this.d1.getText().toString(), this.g1.isChecked(), this.h1.isChecked(), this.k1));
    }

    private void N3() {
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        if (resources == null) {
            return;
        }
        zh1 zh1Var = new zh1(H);
        zh1Var.E(this.R0 == null ? new CharSequence[]{resources.getString(hb2.P0), resources.getString(hb2.O0)} : new CharSequence[]{resources.getString(hb2.P0), resources.getString(hb2.O0), resources.getString(hb2.H1)}, new DialogInterface.OnClickListener() { // from class: qo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatCreateFragment.this.D3(dialogInterface, i);
            }
        });
        zh1Var.w();
    }

    private void O3(Locale locale) {
        this.r1.a(this, NavHostFragment.o2(this), locale, new k2.a() { // from class: po
            @Override // net.metaquotes.channels.k2.a
            public final void a(Locale locale2) {
                ChatCreateFragment.this.E3(locale2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P3(View view, boolean z) {
        if (view != null) {
            view.setEnabled(z);
        }
    }

    private void Q3(final int i) {
        M3();
        this.i1 = i;
        L3();
        View view = this.W0;
        if (view != null) {
            view.setVisibility(i == 0 ? 0 : 8);
        }
        View view2 = this.X0;
        if (view2 != null) {
            view2.setVisibility((i == 1 || i == 2) ? 0 : 8);
        }
        MaterialCheckedView materialCheckedView = this.g1;
        if (materialCheckedView != null) {
            materialCheckedView.setVisibility(i == 1 ? 0 : 8);
        }
        MaterialCheckedView materialCheckedView2 = this.h1;
        if (materialCheckedView2 != null) {
            materialCheckedView2.setVisibility(i != 0 ? 0 : 8);
        }
        LinearLayout linearLayout = this.e1;
        if (linearLayout != null) {
            linearLayout.post(new Runnable() { // from class: ho
                @Override // java.lang.Runnable
                public final void run() {
                    ChatCreateFragment.this.F3(i);
                }
            });
        }
        if (this.a1 != null) {
            this.a1.setHint(ge2.a(i0(), i != 1 ? i != 2 ? hb2.z1 : hb2.f : hb2.Z0, true));
        }
    }

    private void R3(TabLayout tabLayout) {
        if (tabLayout == null) {
            return;
        }
        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            TabLayout.g B = tabLayout.B(i);
            if (B != null) {
                if (i == 0) {
                    B.q(ma2.Y2);
                } else if (i == 1) {
                    B.q(ma2.q1);
                } else if (i == 2) {
                    B.q(ma2.N);
                }
            }
        }
    }

    private void S3() {
        if (this.j1 == null) {
            return;
        }
        if (this.k1 == null) {
            this.k1 = this.q1.getDefault();
        }
        this.j1.setText(this.q1.getDisplayName(this.k1));
    }

    private void T3() {
        p5.v(this.f1);
    }

    private List U3(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != ',') {
                    sb.append(charAt);
                } else if (sb.length() > 0) {
                    try {
                        arrayList.add(URI.create(sb.toString()));
                        sb = new StringBuilder();
                    } catch (Exception unused) {
                        sb = new StringBuilder();
                    }
                }
            }
            if (sb.length() > 0) {
                try {
                    arrayList.add(URI.create(sb.toString()));
                } catch (Exception unused2) {
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ CharSequence d3(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        return (!charSequence.equals("") && Pattern.compile("[$&+,:;=\\\\?@#|/'\"<>\\[\\]_.^*()%!-]").matcher(charSequence).find()) ? "" : charSequence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k3() {
        return n3().length() >= 1;
    }

    private void l3() {
        boolean z;
        EditText editText = this.a1;
        String obj = editText == null ? "" : editText.getText().toString();
        String m3 = m3();
        MaterialCheckedView materialCheckedView = this.g1;
        boolean z2 = true;
        boolean z3 = materialCheckedView != null && materialCheckedView.isChecked();
        MaterialCheckedView materialCheckedView2 = this.h1;
        if (materialCheckedView2 == null || !materialCheckedView2.isChecked()) {
            z = true;
            z2 = false;
        } else {
            z = true;
        }
        EditText editText2 = this.c1;
        List U3 = U3(editText2 == null ? null : editText2.getText().toString());
        boolean z4 = (TextUtils.isEmpty(this.d1.getText()) || u1.matcher(this.d1.getText()).matches()) ? z : false;
        if (z2 && !z4) {
            T3();
            return;
        }
        o3();
        Bundle bundle = new Bundle();
        if (this.i1 == 2) {
            bundle.putSerializable("channel", new wn(obj, m3, z2, U3, this.d1.getText().toString(), this.k1));
        } else {
            bundle.putSerializable("group", new du(obj, m3, z2, z3, U3, this.k1));
        }
        G3(ma2.F2, bundle);
    }

    private String m3() {
        EditText editText = this.b1;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    private String n3() {
        EditText editText = this.a1;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    private void o3() {
        p5.p(this.f1);
    }

    private void p3() {
        this.e1.setOnClickListener(new View.OnClickListener() { // from class: io
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatCreateFragment.this.u3(view);
            }
        });
        this.d1.addTextChangedListener(new b21() { // from class: jo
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
                ChatCreateFragment.this.v3(str);
            }
        });
    }

    private void q3(View view) {
        TabLayout tabLayout = (TabLayout) view.findViewById(ma2.X3);
        R3(tabLayout);
        TabLayout.g B = tabLayout.B(this.i1);
        if (B != null) {
            B.l();
        }
        tabLayout.h(new z11() { // from class: ko
            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void a(TabLayout.g gVar) {
                y11.a(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void b(TabLayout.g gVar) {
                y11.b(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void c(TabLayout.g gVar) {
                y11.c(this, gVar);
            }

            @Override // defpackage.z11
            public final void d(TabLayout.g gVar) {
                ChatCreateFragment.this.w3(gVar);
            }
        });
    }

    private void r3() {
        if (!this.M0.d() || this.y0.a()) {
            return;
        }
        new of(Q1(), R1(), s0()).X(hb2.t).O(ea2.j).Q(new p11() { // from class: to
            @Override // defpackage.p11
            public final void a() {
                ChatCreateFragment.this.x3();
            }
        });
    }

    private void s3(Context context) {
        ImageView imageView = this.Z0;
        if (imageView == null || this.a1 == null || context == null) {
            return;
        }
        if (this.R0 != null) {
            this.Z0.setImageDrawable(new jb(context, this.R0));
        } else {
            imageView.setImageResource(ea2.a);
        }
        this.S0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3() {
        ImageView imageView = this.Z0;
        if (imageView == null || this.S0) {
            return;
        }
        this.S0 = true;
        imageView.postDelayed(this.T0, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        this.d1.requestFocus();
        sc3.h(N(), this.d1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(String str) {
        o3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(TabLayout.g gVar) {
        Q3(gVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3() {
        this.L0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(int i, int i2, Object obj) {
        if (H() == null) {
            return;
        }
        if (i == 13) {
            if (obj instanceof ChatDialog) {
                I3((ChatDialog) obj);
                return;
            } else {
                M2(hb2.u);
                return;
            }
        }
        if (i == 18) {
            if (obj instanceof ChatDialog) {
                I3((ChatDialog) obj);
            } else {
                M2(hb2.u);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3() {
        if (this.S0) {
            s3(N());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void J0(int i, int i2, Intent intent) {
        super.J0(i, i2, intent);
        if (i2 == -1 && i == t1 && intent != null) {
            try {
                Uri data = intent.getData();
                Bitmap s = e2.s(H(), data);
                if (s != null) {
                    this.N0.h(s);
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("VIEW_MODEL_CLASS", fp.class);
                    bundle.putInt("NAV_BACK_STACK", ma2.T);
                    G3(ma2.L2, bundle);
                    return;
                }
                this.p1.a("Chat", "unable to read avatar image from \"" + data + "\"");
            } catch (OutOfMemoryError unused) {
                this.p1.a("Chat", "unable to process avatar image: out of memory");
                System.gc();
                if (H() != null) {
                    M2(hb2.i);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.o, viewGroup, false);
    }

    @Override // net.metaquotes.channels.ChatSearchView.b
    public void d(List list) {
        int size = list == null ? 0 : list.size();
        View view = this.V0;
        if (view != null) {
            view.setVisibility(size == 0 ? 0 : 8);
        }
        ChatSearchView chatSearchView = this.U0;
        if (chatSearchView != null) {
            chatSearchView.setVisibility(size == 0 ? 8 : 0);
        }
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        H2(hb2.G1);
        s3(N());
        Publisher.subscribe(1020, this.O0);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this.O0);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        r3();
        q3(view);
        this.N0 = (fp) new androidx.lifecycle.f0(NavHostFragment.o2(this).s(ma2.T)).b(fp.class);
        this.V0 = view.findViewById(ma2.d2);
        int i = ma2.u0;
        ChatSearchView chatSearchView = (ChatSearchView) view.findViewById(i);
        this.U0 = chatSearchView;
        if (chatSearchView != null) {
            chatSearchView.setMql5Chat(this.o1);
            e1.j(this.U0).c().a();
        }
        ChatSearchView chatSearchView2 = this.U0;
        if (chatSearchView2 != null) {
            chatSearchView2.setOnItemClickListener(this);
            this.U0.setOnDataListener(this);
        }
        View findViewById = view.findViewById(ma2.z0);
        this.Y0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
            e1.j(this.Y0).c().b().a();
        }
        this.Z0 = (ImageView) view.findViewById(ma2.m);
        EditText editText = (EditText) view.findViewById(ma2.r1);
        this.a1 = editText;
        editText.setInputType(145);
        this.a1.setFilters(new InputFilter[]{new InputFilter() { // from class: go
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                return ChatCreateFragment.d3(charSequence, i2, i3, spanned, i4, i5);
            }
        }});
        this.b1 = (EditText) view.findViewById(ma2.F0);
        this.c1 = (EditText) view.findViewById(ma2.S1);
        this.e1 = (LinearLayout) view.findViewById(ma2.G1);
        this.d1 = (EditText) view.findViewById(ma2.H1);
        this.f1 = (TextView) view.findViewById(ma2.I1);
        this.g1 = (MaterialCheckedView) view.findViewById(ma2.R1);
        this.h1 = (MaterialCheckedView) view.findViewById(ma2.b3);
        this.W0 = view.findViewById(ma2.Q2);
        this.X0 = view.findViewById(ma2.P2);
        this.j1 = (ValueField) view.findViewById(ma2.L1);
        this.l1 = (EditText) view.findViewById(ma2.Q0);
        this.m1 = (ImageView) view.findViewById(ma2.z3);
        Q3(this.i1);
        J3(null, i);
        EditText editText2 = this.a1;
        if (editText2 != null) {
            editText2.addTextChangedListener(this.P0);
        }
        EditText editText3 = this.b1;
        if (editText3 != null) {
            editText3.addTextChangedListener(this.Q0);
        }
        ImageView imageView = this.Z0;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ValueField valueField = this.j1;
        if (valueField != null) {
            valueField.setOnClickListener(this);
        }
        this.l1.addTextChangedListener(new b21() { // from class: lo
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                a21.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                a21.b(this, charSequence, i2, i3, i4);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                a21.c(this, charSequence, i2, i3, i4);
            }

            @Override // defpackage.b21
            public final void q(String str) {
                ChatCreateFragment.this.A3(str);
            }
        });
        this.m1.setOnClickListener(new View.OnClickListener() { // from class: mo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatCreateFragment.this.B3(view2);
            }
        });
        this.h1.setOnClickListener(new View.OnClickListener() { // from class: no
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatCreateFragment.this.C3(view2);
            }
        });
        p3();
        S3();
        this.N0.g().j(t0(), new zx1() { // from class: oo
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatCreateFragment.this.H3((Bitmap) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == ma2.z0) {
            l3();
        } else if (id == ma2.m) {
            N3();
        } else if (id == ma2.L1) {
            O3(this.k1);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ChatUser d2 = this.U0.d(i);
        if (d2 == null || d2.login == null) {
            return;
        }
        this.o1.R0(d2);
    }

    @Override // net.metaquotes.channels.n
    protected boolean r2() {
        return false;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ChatCreateFragment chatCreateFragment = ChatCreateFragment.this;
            chatCreateFragment.P3(chatCreateFragment.Y0, ChatCreateFragment.this.k3());
            ChatCreateFragment.this.t3();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ChatCreateFragment chatCreateFragment = ChatCreateFragment.this;
            chatCreateFragment.P3(chatCreateFragment.Y0, ChatCreateFragment.this.k3());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
