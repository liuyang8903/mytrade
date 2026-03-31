package net.metaquotes.channels;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.af2;
import defpackage.b21;
import defpackage.du;
import defpackage.e82;
import defpackage.fp;
import defpackage.hb2;
import defpackage.ix0;
import defpackage.m11;
import defpackage.ma2;
import defpackage.mz;
import defpackage.rr1;
import defpackage.ss1;
import defpackage.wk2;
import defpackage.wn;
import defpackage.za2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatGroupConstructor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatGroupConstructor extends r1 implements AdapterView.OnItemClickListener, View.OnClickListener {
    private final List L0;
    private ViewGroup M0;
    private ChatSearchView N0;
    private View O0;
    private View P0;
    private EditText Q0;
    private ImageView R0;
    e2 S0;
    ss1 T0;
    m11 U0;
    private final View.OnClickListener V0;
    private final e82 W0;
    private fp X0;
    private final af2 Y0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements e82 {
        a() {
        }

        @Override // defpackage.e82
        public void a(int i, int i2, Object obj) {
            if (ChatGroupConstructor.this.H() == null) {
                return;
            }
            if (i != 18) {
                if (i == 16 && i2 == -9) {
                    ChatGroupConstructor.this.M2(hb2.S);
                    return;
                }
                return;
            }
            if (obj instanceof ChatDialog) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((ChatDialog) obj).id);
                rr1.a aVar = new rr1.a();
                if (ChatGroupConstructor.this.y0.a()) {
                    ChatGroupConstructor chatGroupConstructor = ChatGroupConstructor.this;
                    chatGroupConstructor.T0.c(chatGroupConstructor);
                } else {
                    aVar.g(ChatGroupConstructor.this.U0.b(), false);
                }
                ChatGroupConstructor.this.T0.b(ChatGroupConstructor.this.y0.a() ? ma2.w0 : ma2.s0, ma2.H2, bundle, aVar.a());
            } else if (-13 == i2) {
                ChatGroupConstructor.this.M2(hb2.J);
                ChatGroupConstructor chatGroupConstructor2 = ChatGroupConstructor.this;
                chatGroupConstructor2.T0.c(chatGroupConstructor2);
            } else {
                ChatGroupConstructor.this.M2(hb2.u);
            }
            ChatGroupConstructor.this.O0.setEnabled(true);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements af2 {
        b() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            if (ChatGroupConstructor.this.N0 != null) {
                ChatGroupConstructor.this.N0.e(new ArrayList());
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (ChatGroupConstructor.this.N0 != null) {
                ChatGroupConstructor.this.N0.e(list);
            }
        }
    }

    public ChatGroupConstructor() {
        super(2);
        this.L0 = new ArrayList();
        this.V0 = new View.OnClickListener() { // from class: gu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatGroupConstructor.this.b3(view);
            }
        };
        this.W0 = new a();
        this.Y0 = new b();
    }

    private void W2(ChatUser chatUser) {
        FragmentActivity H = H();
        if (H == null || chatUser == null) {
            return;
        }
        for (int i = 0; i < this.L0.size(); i++) {
            if (((ChatUser) this.L0.get(i)).id == chatUser.id) {
                return;
            }
        }
        this.L0.add(chatUser);
        mz mzVar = new mz(H, this.S0);
        mzVar.setUser(chatUser);
        mzVar.setOnClickListener(this.V0);
        this.M0.addView(mzVar);
        this.N0.c(this.L0);
    }

    private void X2() {
        if (s0() == null) {
            return;
        }
        Bundle L = L();
        if (L == null) {
            this.T0.c(this);
            return;
        }
        du duVar = (du) L.getSerializable("group");
        wn wnVar = (wn) L.getSerializable("channel");
        Bitmap bitmap = (Bitmap) this.X0.g().f();
        if (wnVar != null) {
            this.S0.A(wnVar, bitmap, a3(), null);
        } else if (duVar != null) {
            this.S0.B(duVar, bitmap, a3(), null);
        }
        this.O0.setEnabled(false);
    }

    private void Y2(ChatUser chatUser) {
        if (chatUser == null) {
            return;
        }
        for (int i = 0; i < this.L0.size(); i++) {
            if (((ChatUser) this.L0.get(i)).id == chatUser.id) {
                this.L0.remove(i);
                this.M0.removeViewAt(i);
                this.N0.c(this.L0);
                return;
            }
        }
    }

    private String Z2(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        Serializable serializable = bundle.getSerializable("group");
        if (serializable instanceof du) {
            return ((du) serializable).d();
        }
        Serializable serializable2 = bundle.getSerializable("channel");
        if (serializable2 instanceof wn) {
            return ((wn) serializable2).e();
        }
        return null;
    }

    private List a3() {
        ArrayList arrayList = new ArrayList(this.L0.size());
        for (int i = 0; i < this.L0.size(); i++) {
            arrayList.add(Long.valueOf(((ChatUser) this.L0.get(i)).id));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        Object tag = view == null ? null : view.getTag();
        if (tag instanceof ChatUser) {
            Y2((ChatUser) tag);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3(String str) {
        e3(str, ma2.v0);
        w2(this.R0, TextUtils.isEmpty(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        this.Q0.setText("");
    }

    private void e3(String str, int i) {
        boolean z = TextUtils.isEmpty(str) || str.trim().length() < 3;
        this.P0.setVisibility(z ? 0 : 8);
        this.N0.setVisibility(z ? 8 : 0);
        if (str != null) {
            str = str.trim();
        }
        if (str != null && str.length() >= 3) {
            this.S0.r(new wk2(str, this.Y0));
        } else if (TextUtils.isEmpty(str)) {
            this.S0.r(new ix0(4, i));
        }
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        this.X0 = (fp) new androidx.lifecycle.f0(NavHostFragment.o2(this).s(ma2.T)).b(fp.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.n, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        String Z2 = Z2(L());
        if (TextUtils.isEmpty(Z2)) {
            H2(hb2.e);
        } else {
            I2(Z2);
        }
        Publisher.subscribe(1020, this.W0);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this.W0);
        this.S0.a1();
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.M0 = (ViewGroup) view.findViewById(ma2.V1);
        this.P0 = view.findViewById(ma2.Z0);
        int i = ma2.v0;
        ChatSearchView chatSearchView = (ChatSearchView) view.findViewById(i);
        this.N0 = chatSearchView;
        if (chatSearchView != null) {
            chatSearchView.setMql5Chat(this.S0);
            this.N0.setOnItemClickListener(this);
        }
        this.Q0 = (EditText) view.findViewById(ma2.Q0);
        this.R0 = (ImageView) view.findViewById(ma2.z3);
        this.Q0.addTextChangedListener(new b21() { // from class: eu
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
                ChatGroupConstructor.this.c3(str);
            }
        });
        this.R0.setOnClickListener(new View.OnClickListener() { // from class: fu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatGroupConstructor.this.d3(view2);
            }
        });
        e3(null, i);
        View findViewById = view.findViewById(ma2.z0);
        this.O0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        X2();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ChatUser d = this.N0.d(i);
        if (d == null || d.login == null) {
            return;
        }
        for (int i2 = 0; i2 < this.L0.size(); i2++) {
            if (((ChatUser) this.L0.get(i2)).id == d.id) {
                Y2(d);
                return;
            }
        }
        W2(d);
        this.Q0.setText("");
    }
}
