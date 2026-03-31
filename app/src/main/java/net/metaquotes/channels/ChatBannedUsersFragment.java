package net.metaquotes.channels;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.b21;
import defpackage.c71;
import defpackage.e21;
import defpackage.ea2;
import defpackage.fn;
import defpackage.hb2;
import defpackage.m11;
import defpackage.ma2;
import defpackage.of;
import defpackage.p11;
import defpackage.p5;
import defpackage.sn;
import defpackage.ss1;
import defpackage.za2;
import defpackage.zh1;
import defpackage.zx1;
import java.util.List;
import java.util.Objects;
import net.metaquotes.channels.ChatBannedUsersFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatBannedUsersFragment extends j1 {
    ss1 L0;
    m11 M0;
    private sn N0;
    private a O0;
    private View P0;
    private EditText Q0;
    private ImageView R0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a extends c71 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.channels.ChatBannedUsersFragment$a$a, reason: collision with other inner class name */
        public class C0114a extends RecyclerView.d0 {
            private final AppCompatTextView u;
            private final AppCompatTextView v;
            private final ImageView w;

            public C0114a(View view) {
                super(view);
                this.u = (AppCompatTextView) view.findViewById(ma2.A2);
                this.v = (AppCompatTextView) view.findViewById(ma2.Y1);
                this.w = (ImageView) view.findViewById(ma2.y1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void Q(ChatUser chatUser, View view) {
                ChatBannedUsersFragment.this.i3(chatUser);
            }

            public void P(final ChatUser chatUser) {
                fn.c(chatUser).c(this.w).e();
                this.u.setText(chatUser.name);
                this.v.setText(chatUser.login);
                this.a.setOnClickListener(new View.OnClickListener() { // from class: on
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatBannedUsersFragment.a.C0114a.this.Q(chatUser, view);
                    }
                });
            }
        }

        @Override // defpackage.c71
        protected int O(int i) {
            return za2.D;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public boolean I(ChatUser chatUser, ChatUser chatUser2) {
            return Objects.equals(chatUser, chatUser2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public boolean J(ChatUser chatUser, ChatUser chatUser2) {
            return chatUser.id == chatUser2.id;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public void P(C0114a c0114a, ChatUser chatUser) {
            c0114a.P(chatUser);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public C0114a R(View view, int i) {
            return new C0114a(view);
        }

        private a() {
        }
    }

    private void Z2() {
        if (!this.M0.d() || this.y0.a()) {
            return;
        }
        new of(H(), N(), s0()).X(hb2.o).O(ea2.j).Q(new p11() { // from class: kn
            @Override // defpackage.p11
            public final void a() {
                ChatBannedUsersFragment.this.c3();
            }
        });
    }

    private void a3() {
        sn snVar = (sn) new androidx.lifecycle.f0(this).b(sn.class);
        this.N0 = snVar;
        snVar.i().j(t0(), new zx1() { // from class: hn
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatBannedUsersFragment.this.d3((List) obj);
            }
        });
    }

    private void b3() {
        this.P0 = t2(ma2.Z0);
        ImageView imageView = (ImageView) t2(ma2.E1);
        this.R0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: in
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatBannedUsersFragment.this.e3(view);
            }
        });
        EditText editText = (EditText) t2(ma2.Q0);
        this.Q0 = editText;
        editText.addTextChangedListener(new b21() { // from class: jn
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
                ChatBannedUsersFragment.this.f3(str);
            }
        });
        RecyclerView recyclerView = (RecyclerView) t2(ma2.j3);
        recyclerView.setItemAnimator(null);
        a aVar = new a();
        this.O0 = aVar;
        recyclerView.setAdapter(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3() {
        this.L0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d3(List list) {
        P2(this.P0, list.isEmpty());
        this.O0.S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        this.Q0.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(String str) {
        p5.k(this.R0, 100);
        P2(this.R0, !TextUtils.isEmpty(str));
        this.N0.l(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        M2(hb2.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(ChatUser chatUser, DialogInterface dialogInterface, int i) {
        this.N0.m(chatUser, new e21() { // from class: nn
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatBannedUsersFragment.this.g3((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3(final ChatUser chatUser) {
        new zh1(R1()).u(p0(hb2.u0, chatUser.name)).N(o0(hb2.t0), new DialogInterface.OnClickListener() { // from class: ln
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatBannedUsersFragment.this.h3(chatUser, dialogInterface, i);
            }
        }).J(o0(hb2.d), new DialogInterface.OnClickListener() { // from class: mn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).w();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.m, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        if (this.M0.d()) {
            return;
        }
        H2(hb2.o);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        Z2();
        b3();
        a3();
        this.N0.k();
    }
}
