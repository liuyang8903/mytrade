package net.metaquotes.channels;

import android.app.AlertDialog;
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
import defpackage.aa2;
import defpackage.ax0;
import defpackage.c12;
import defpackage.dx0;
import defpackage.en;
import defpackage.f52;
import defpackage.fb;
import defpackage.ff;
import defpackage.gm1;
import defpackage.jl1;
import defpackage.kt2;
import defpackage.lt;
import defpackage.m42;
import defpackage.n31;
import defpackage.no;
import defpackage.nx0;
import defpackage.o5;
import defpackage.p12;
import defpackage.px0;
import defpackage.rv0;
import defpackage.ty1;
import defpackage.u02;
import defpackage.ui1;
import defpackage.vt;
import defpackage.x12;
import defpackage.xy2;
import defpackage.yp1;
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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatCreateFragment extends j1 implements AdapterView.OnItemClickListener, ChatSearchView.b, View.OnClickListener {
    public static final int t1 = c12.i0 + 1;
    private static final Pattern u1 = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]{4,63}$");
    gm1 L0;
    ax0 M0;
    private no N0;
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
    d2 o1;
    n31 p1;
    kt2 q1;
    k2 r1;
    private final ty1 O0 = new ty1() { // from class: yn
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            ChatCreateFragment.this.w3(i, i2, obj);
        }
    };
    private final TextWatcher P0 = new a();
    private final TextWatcher Q0 = new b();
    private Bitmap R0 = null;
    private boolean S0 = false;
    private final Runnable T0 = new Runnable() { // from class: zn
        @Override // java.lang.Runnable
        public final void run() {
            ChatCreateFragment.this.x3();
        }
    };
    private int i1 = 0;
    private Locale k1 = null;
    private Map n1 = new HashMap();
    private final f52 s1 = new c();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements f52 {
        c() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            if (ChatCreateFragment.this.U0 != null) {
                ChatCreateFragment.this.U0.e(new ArrayList());
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (ChatCreateFragment.this.U0 != null) {
                ChatCreateFragment.this.U0.e(list);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
    public /* synthetic */ void A3(View view) {
        this.e1.setVisibility((this.h1.isChecked() && this.i1 == 2) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            vt.c(this, t1);
        } else if (i == 1) {
            vt.b(this, t1, "image/*");
        } else {
            if (i != 2) {
                return;
            }
            I3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(Locale locale) {
        this.k1 = locale;
        Q3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(int i) {
        MaterialCheckedView materialCheckedView;
        this.e1.setVisibility((i == 2 && (materialCheckedView = this.h1) != null && materialCheckedView.isChecked()) ? 0 : 8);
    }

    private void E3(int i, Bundle bundle) {
        NavHostFragment.o2(this).K(i, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F3(Bitmap bitmap) {
        this.R0 = bitmap;
        r3();
        N3(this.Y0, i3());
    }

    private void G3(ChatDialog chatDialog) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        jl1.a aVar = new jl1.a();
        if (this.y0.a()) {
            this.L0.c(this);
        } else {
            aVar.g(this.M0.b(), false);
        }
        this.L0.b(this.y0.a() ? c12.z0 : c12.v0, c12.M2, bundle, aVar.a());
    }

    private void H3(String str, int i) {
        if (str != null) {
            str = str.trim();
        }
        if (str != null && str.length() >= 3) {
            this.o1.r(new aa2(str, this.s1));
        } else if (!TextUtils.isEmpty(str) && i == c12.x0) {
            d(null);
        }
    }

    private void I3() {
        this.N0.o(null);
        r3();
        N3(this.Y0, i3());
    }

    private void J3() {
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
        Q3();
        N3(this.Y0, i3());
    }

    private void K3() {
        this.n1.put(Integer.valueOf(this.i1), new d(this.a1.getText().toString(), k3(), this.c1.getText().toString(), this.d1.getText().toString(), this.g1.isChecked(), this.h1.isChecked(), this.k1));
    }

    private void L3() {
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        if (resources == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(H);
        builder.setItems(this.R0 == null ? new CharSequence[]{resources.getString(x12.P0), resources.getString(x12.O0)} : new CharSequence[]{resources.getString(x12.P0), resources.getString(x12.O0), resources.getString(x12.H1)}, new DialogInterface.OnClickListener() { // from class: xn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatCreateFragment.this.B3(dialogInterface, i);
            }
        });
        builder.show();
    }

    private void M3(Locale locale) {
        this.r1.a(this, NavHostFragment.o2(this), locale, new k2.a() { // from class: wn
            @Override // net.metaquotes.channels.k2.a
            public final void a(Locale locale2) {
                ChatCreateFragment.this.C3(locale2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N3(View view, boolean z) {
        if (view != null) {
            view.setEnabled(z);
        }
    }

    private void O3(final int i) {
        K3();
        this.i1 = i;
        J3();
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
            linearLayout.post(new Runnable() { // from class: on
                @Override // java.lang.Runnable
                public final void run() {
                    ChatCreateFragment.this.D3(i);
                }
            });
        }
        if (this.a1 != null) {
            this.a1.setHint(m42.a(i0(), i != 1 ? i != 2 ? x12.z1 : x12.f : x12.Z0, true));
        }
    }

    private void P3(TabLayout tabLayout) {
        if (tabLayout == null) {
            return;
        }
        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            TabLayout.g B = tabLayout.B(i);
            if (B != null) {
                if (i == 0) {
                    B.q(c12.d3);
                } else if (i == 1) {
                    B.q(c12.v1);
                } else if (i == 2) {
                    B.q(c12.Q);
                }
            }
        }
    }

    private void Q3() {
        if (this.j1 == null) {
            return;
        }
        if (this.k1 == null) {
            this.k1 = this.q1.getDefault();
        }
        this.j1.setText(this.q1.getDisplayName(this.k1));
    }

    private void R3() {
        o5.v(this.f1);
    }

    private List S3(String str) {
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

    public static /* synthetic */ CharSequence b3(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        return (!charSequence.equals("") && Pattern.compile("[$&+,:;=\\\\?@#|/'\"<>\\[\\]_.^*()%!-]").matcher(charSequence).find()) ? "" : charSequence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i3() {
        return l3().length() >= 1;
    }

    private void j3() {
        EditText editText = this.a1;
        String obj = editText == null ? "" : editText.getText().toString();
        String k3 = k3();
        MaterialCheckedView materialCheckedView = this.g1;
        boolean z = materialCheckedView != null && materialCheckedView.isChecked();
        MaterialCheckedView materialCheckedView2 = this.h1;
        boolean z2 = materialCheckedView2 != null && materialCheckedView2.isChecked();
        EditText editText2 = this.c1;
        List S3 = S3(editText2 == null ? null : editText2.getText().toString());
        boolean z3 = TextUtils.isEmpty(this.d1.getText()) || u1.matcher(this.d1.getText()).matches();
        if (z2 && !z3) {
            R3();
            return;
        }
        m3();
        Bundle bundle = new Bundle();
        if (this.i1 == 2) {
            bundle.putSerializable("channel", new en(obj, k3, z2, S3, this.d1.getText().toString(), this.k1));
        } else {
            bundle.putSerializable("group", new lt(obj, k3, z2, z, S3, this.k1));
        }
        E3(c12.K2, bundle);
    }

    private String k3() {
        EditText editText = this.b1;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    private String l3() {
        EditText editText = this.a1;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    private void m3() {
        o5.p(this.f1);
    }

    private void n3() {
        this.e1.setOnClickListener(new View.OnClickListener() { // from class: pn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatCreateFragment.this.s3(view);
            }
        });
        this.d1.addTextChangedListener(new px0() { // from class: qn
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
                ChatCreateFragment.this.t3(str);
            }
        });
    }

    private void o3(View view) {
        TabLayout tabLayout = (TabLayout) view.findViewById(c12.d4);
        P3(tabLayout);
        TabLayout.g B = tabLayout.B(this.i1);
        if (B != null) {
            B.l();
        }
        tabLayout.h(new nx0() { // from class: rn
            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void a(TabLayout.g gVar) {
                mx0.a(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void b(TabLayout.g gVar) {
                mx0.b(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void c(TabLayout.g gVar) {
                mx0.c(this, gVar);
            }

            @Override // defpackage.nx0
            public final void d(TabLayout.g gVar) {
                ChatCreateFragment.this.u3(gVar);
            }
        });
    }

    private void p3() {
        if (!this.M0.d() || this.y0.a()) {
            return;
        }
        new ff(Q1(), R1(), s0()).X(x12.t).O(u02.j).Q(new dx0() { // from class: ao
            @Override // defpackage.dx0
            public final void a() {
                ChatCreateFragment.this.v3();
            }
        });
    }

    private void q3(Context context) {
        ImageView imageView = this.Z0;
        if (imageView == null || this.a1 == null || context == null) {
            return;
        }
        if (this.R0 != null) {
            this.Z0.setImageDrawable(new fb(context, this.R0));
        } else {
            imageView.setImageResource(u02.b);
        }
        this.S0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3() {
        ImageView imageView = this.Z0;
        if (imageView == null || this.S0) {
            return;
        }
        this.S0 = true;
        imageView.postDelayed(this.T0, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s3(View view) {
        this.d1.requestFocus();
        xy2.h(N(), this.d1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3(String str) {
        m3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(TabLayout.g gVar) {
        O3(gVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3() {
        this.L0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(int i, int i2, Object obj) {
        if (H() == null) {
            return;
        }
        if (i == 13) {
            if (obj instanceof ChatDialog) {
                G3((ChatDialog) obj);
                return;
            } else {
                K2(x12.u);
                return;
            }
        }
        if (i == 18) {
            if (obj instanceof ChatDialog) {
                G3((ChatDialog) obj);
            } else {
                K2(x12.u);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3() {
        if (this.S0) {
            q3(N());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(String str) {
        H3(str, c12.x0);
        v2(this.m1, TextUtils.isEmpty(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        this.l1.setText("");
    }

    @Override // androidx.fragment.app.Fragment
    public void J0(int i, int i2, Intent intent) {
        super.J0(i, i2, intent);
        if (i2 == -1 && i == t1 && intent != null) {
            try {
                Uri data = intent.getData();
                Bitmap s = d2.s(H(), data);
                if (s != null) {
                    this.N0.o(s);
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("VIEW_MODEL_CLASS", no.class);
                    bundle.putInt("NAV_BACK_STACK", c12.W);
                    E3(c12.Q2, bundle);
                    return;
                }
                this.p1.a("Chat", "unable to read avatar image from \"" + data + "\"");
            } catch (OutOfMemoryError unused) {
                this.p1.a("Chat", "unable to process avatar image: out of memory");
                System.gc();
                if (H() != null) {
                    K2(x12.i);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.o, viewGroup, false);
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
        G2(x12.G1);
        H();
        q3(N());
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
        p3();
        o3(view);
        ui1 s = NavHostFragment.o2(this).s(c12.W);
        this.N0 = (no) new androidx.lifecycle.f0(s, rv0.a(R1(), s)).b(no.class);
        this.V0 = view.findViewById(c12.i2);
        int i = c12.x0;
        ChatSearchView chatSearchView = (ChatSearchView) view.findViewById(i);
        this.U0 = chatSearchView;
        if (chatSearchView != null) {
            chatSearchView.setMql5Chat(this.o1);
        }
        ChatSearchView chatSearchView2 = this.U0;
        if (chatSearchView2 != null) {
            chatSearchView2.setOnItemClickListener(this);
            this.U0.setOnDataListener(this);
        }
        View findViewById = view.findViewById(c12.C0);
        this.Y0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        this.Z0 = (ImageView) view.findViewById(c12.m);
        EditText editText = (EditText) view.findViewById(c12.w1);
        this.a1 = editText;
        editText.setInputType(145);
        this.a1.setFilters(new InputFilter[]{new InputFilter() { // from class: nn
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                return ChatCreateFragment.b3(charSequence, i2, i3, spanned, i4, i5);
            }
        }});
        this.b1 = (EditText) view.findViewById(c12.I0);
        this.c1 = (EditText) view.findViewById(c12.X1);
        this.e1 = (LinearLayout) view.findViewById(c12.L1);
        this.d1 = (EditText) view.findViewById(c12.M1);
        this.f1 = (TextView) view.findViewById(c12.N1);
        this.g1 = (MaterialCheckedView) view.findViewById(c12.W1);
        this.h1 = (MaterialCheckedView) view.findViewById(c12.g3);
        this.W0 = view.findViewById(c12.V2);
        this.X0 = view.findViewById(c12.U2);
        this.j1 = (ValueField) view.findViewById(c12.Q1);
        this.l1 = (EditText) view.findViewById(c12.V0);
        this.m1 = (ImageView) view.findViewById(c12.F3);
        O3(this.i1);
        H3(null, i);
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
        this.l1.addTextChangedListener(new px0() { // from class: sn
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                ox0.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                ox0.b(this, charSequence, i2, i3, i4);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                ox0.c(this, charSequence, i2, i3, i4);
            }

            @Override // defpackage.px0
            public final void q(String str) {
                ChatCreateFragment.this.y3(str);
            }
        });
        this.m1.setOnClickListener(new View.OnClickListener() { // from class: tn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatCreateFragment.this.z3(view2);
            }
        });
        this.h1.setOnClickListener(new View.OnClickListener() { // from class: un
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatCreateFragment.this.A3(view2);
            }
        });
        n3();
        Q3();
        this.N0.m().j(t0(), new yp1() { // from class: vn
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatCreateFragment.this.F3((Bitmap) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == c12.C0) {
            j3();
        } else if (id == c12.m) {
            L3();
        } else if (id == c12.Q1) {
            M3(this.k1);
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ChatCreateFragment chatCreateFragment = ChatCreateFragment.this;
            chatCreateFragment.N3(chatCreateFragment.Y0, ChatCreateFragment.this.i3());
            ChatCreateFragment.this.r3();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ChatCreateFragment chatCreateFragment = ChatCreateFragment.this;
            chatCreateFragment.N3(chatCreateFragment.Y0, ChatCreateFragment.this.i3());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
