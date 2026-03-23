package net.metaquotes.channels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import defpackage.c12;
import defpackage.j02;
import defpackage.mm;
import defpackage.p12;
import defpackage.q52;
import defpackage.ty;
import defpackage.ty1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatSearchView extends ListView {
    private final c m;
    private WeakReference n;
    private final ty1 o;
    private d2 p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ty1 {
        a() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            if (i2 != ChatSearchView.this.getId()) {
                return;
            }
            if (i == 0) {
                ChatSearchView.this.m.notifyDataSetChanged();
            } else {
                if (i != 19) {
                    return;
                }
                ChatSearchView.this.e((List) obj);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        void d(List list);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class c extends BaseAdapter {
        private List m = new ArrayList();
        private HashSet n = new HashSet();
        private final Context o;

        public c(Context context) {
            this.o = context;
        }

        void a(List list) {
            this.n.clear();
            for (int i = 0; i < list.size(); i++) {
                this.n.add(Long.valueOf(((ChatUser) list.get(i)).id));
            }
            notifyDataSetChanged();
        }

        public void c(List list) {
            if (list == null) {
                this.m = new ArrayList();
            } else {
                this.m = list;
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.m.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            if (i < 0 || i >= this.m.size()) {
                return null;
            }
            return this.m.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            LayoutInflater layoutInflater = (LayoutInflater) this.o.getSystemService("layout_inflater");
            if (view == null) {
                view = layoutInflater.inflate(p12.T, viewGroup, false);
            }
            ChatUser chatUser = (ChatUser) getItem(i);
            ImageView imageView = (ImageView) view.findViewById(c12.D1);
            ImageView imageView2 = (ImageView) view.findViewById(c12.F1);
            TextView textView = (TextView) view.findViewById(c12.F2);
            TextView textView2 = (TextView) view.findViewById(c12.d2);
            if (chatUser != null) {
                if (textView != null) {
                    textView.setText(ty.b(chatUser));
                }
                if (textView2 != null) {
                    textView2.setText(chatUser.login);
                }
                if (imageView != null && imageView2 != null) {
                    if (this.n.contains(Long.valueOf(chatUser.id))) {
                        imageView.setVisibility(8);
                        imageView2.setVisibility(0);
                        view.setBackgroundResource(j02.s);
                        return view;
                    }
                    imageView.setImageDrawable(mm.b(this.o, ChatSearchView.this.p, chatUser));
                    imageView.setVisibility(0);
                    imageView2.setVisibility(8);
                    view.setBackgroundDrawable(new q52(-7829368));
                }
            }
            return view;
        }
    }

    public ChatSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = new a();
        c cVar = new c(context);
        this.m = cVar;
        setAdapter((ListAdapter) cVar);
    }

    public void c(List list) {
        this.m.a(list);
    }

    public ChatUser d(int i) {
        return (ChatUser) this.m.getItem(i);
    }

    public void e(List list) {
        WeakReference weakReference = this.n;
        b bVar = weakReference == null ? null : (b) weakReference.get();
        try {
            this.m.c(list);
            if (bVar != null) {
                bVar.d(list);
            }
        } catch (ClassCastException unused) {
        }
    }

    @Override // android.widget.AdapterView
    public int getCount() {
        return this.m.getCount();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Publisher.subscribe(1020, this.o);
        deferNotifyDataSetChanged();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Publisher.unsubscribe(1020, this.o);
    }

    public void setMql5Chat(d2 d2Var) {
        this.p = d2Var;
    }

    public void setOnDataListener(b bVar) {
        this.n = new WeakReference(bVar);
    }

    public ChatSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new a();
        c cVar = new c(context);
        this.m = cVar;
        setAdapter((ListAdapter) cVar);
    }
}
