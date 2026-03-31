package net.metaquotes.channels;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import defpackage.af2;
import defpackage.ag2;
import defpackage.ix0;
import defpackage.ma2;
import defpackage.mb2;
import defpackage.nl1;
import defpackage.wk2;
import defpackage.za2;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatSearchView;
import net.metaquotes.channels.SearchView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class b extends PopupWindow implements SearchView.b, AdapterView.OnItemClickListener, ChatSearchView.b {
    private ChatSearchView m;
    private View n;
    private List o;
    private final e2 p;
    private final long q;
    private final af2 r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements af2 {
        a() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            if (b.this.m != null) {
                b.this.m.e(new ArrayList());
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (b.this.m != null) {
                b.this.m.e(list);
            }
        }
    }

    b(Context context, e2 e2Var, long j) {
        super(context);
        this.r = new a();
        this.p = e2Var;
        this.q = j;
        View inflate = View.inflate(context, za2.I, null);
        setContentView(inflate);
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(mb2.a);
        setHeight(-2);
        setWidth(300);
        Resources resources = context.getResources();
        if (resources != null) {
            setBackgroundDrawable(new ag2(resources, 0, nl1.b(2.0f), nl1.b(5.0f), nl1.b(5.0f)));
            setWidth((int) nl1.b(300.0f));
        }
        c(inflate, null);
    }

    public void b(List list) {
        this.o = list;
        this.m.c(list);
    }

    public void c(View view, Bundle bundle) {
        SearchView searchView = (SearchView) view.findViewById(ma2.l1);
        if (searchView != null) {
            searchView.b("", true);
            searchView.setOnQueryTextListener(this);
        }
        this.m = (ChatSearchView) view.findViewById(ma2.u0);
        this.n = view.findViewById(ma2.d2);
        ChatSearchView chatSearchView = this.m;
        if (chatSearchView != null) {
            chatSearchView.setMql5Chat(this.p);
            this.m.setOnItemClickListener(this);
            this.m.setOnDataListener(this);
        }
    }

    @Override // net.metaquotes.channels.ChatSearchView.b
    public void d(List list) {
        int size = list == null ? 0 : list.size();
        View view = this.n;
        if (view != null) {
            view.setVisibility(size == 0 ? 0 : 8);
        }
        ChatSearchView chatSearchView = this.m;
        if (chatSearchView != null) {
            chatSearchView.setVisibility(size == 0 ? 8 : 0);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ChatUser d = this.m.d(i);
        ChatDialog J = this.p.J(this.q);
        if (d == null || d.login == null || J == null) {
            return;
        }
        if (this.o != null) {
            for (int i2 = 0; i2 < this.o.size(); i2++) {
                if (((ChatUser) this.o.get(i2)).id == d.id) {
                    return;
                }
            }
        }
        if (this.p.q0(J.id, d)) {
            dismiss();
        }
    }

    @Override // net.metaquotes.channels.SearchView.b
    public boolean onQueryTextChange(String str) {
        if (str != null) {
            str = str.trim();
        }
        if (str != null && str.length() >= 3) {
            this.p.r(new wk2(str, this.r));
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            this.p.r(new ix0(4, ma2.u0));
            return true;
        }
        d(null);
        return true;
    }

    @Override // net.metaquotes.channels.SearchView.b
    public boolean onQueryTextSubmit(String str) {
        return false;
    }
}
