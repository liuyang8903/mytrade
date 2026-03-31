package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import defpackage.qa0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pa0 extends BaseAdapter implements Filterable, qa0.a {
    protected boolean m;
    protected boolean n;
    protected Cursor o;
    protected Context p;
    protected int q;
    protected a r;
    protected DataSetObserver s;
    protected qa0 t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class a extends ContentObserver {
        a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            pa0.this.j();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            pa0 pa0Var = pa0.this;
            pa0Var.m = true;
            pa0Var.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            pa0 pa0Var = pa0.this;
            pa0Var.m = false;
            pa0Var.notifyDataSetInvalidated();
        }
    }

    public pa0(Context context, Cursor cursor, boolean z) {
        g(context, cursor, z ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor k = k(cursor);
        if (k != null) {
            k.close();
        }
    }

    @Override // qa0.a
    public Cursor c() {
        return this.o;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void f(View view, Context context, Cursor cursor);

    void g(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.n = true;
        } else {
            this.n = false;
        }
        boolean z = cursor != null;
        this.o = cursor;
        this.m = z;
        this.p = context;
        this.q = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.r = new a();
            this.s = new b();
        } else {
            this.r = null;
            this.s = null;
        }
        if (z) {
            a aVar = this.r;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.s;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.m || (cursor = this.o) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.m) {
            return null;
        }
        this.o.moveToPosition(i);
        if (view == null) {
            view = h(this.p, this.o, viewGroup);
        }
        f(view, this.p, this.o);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.t == null) {
            this.t = new qa0(this);
        }
        return this.t;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.m || (cursor = this.o) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.o;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.m && (cursor = this.o) != null && cursor.moveToPosition(i)) {
            return this.o.getLong(this.q);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.m) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.o.moveToPosition(i)) {
            if (view == null) {
                view = i(this.p, this.o, viewGroup);
            }
            f(view, this.p, this.o);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View i(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void j() {
        Cursor cursor;
        if (!this.n || (cursor = this.o) == null || cursor.isClosed()) {
            return;
        }
        this.m = this.o.requery();
    }

    public Cursor k(Cursor cursor) {
        Cursor cursor2 = this.o;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a aVar = this.r;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.s;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.o = cursor;
        if (cursor == null) {
            this.q = -1;
            this.m = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        a aVar2 = this.r;
        if (aVar2 != null) {
            cursor.registerContentObserver(aVar2);
        }
        DataSetObserver dataSetObserver2 = this.s;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.q = cursor.getColumnIndexOrThrow("_id");
        this.m = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
