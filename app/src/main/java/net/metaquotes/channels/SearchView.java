package net.metaquotes.channels;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.SearchView;
import android.widget.TextView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SearchView extends FrameLayout {
    private b m;
    private android.widget.SearchView n;
    private TextView o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements SearchView.OnQueryTextListener {
        a() {
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            return SearchView.this.m != null && SearchView.this.m.onQueryTextChange(str);
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            return SearchView.this.m != null && SearchView.this.m.onQueryTextSubmit(str);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = null;
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        d(context, attributeSet);
    }

    private void d(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        if (attributeSet != null) {
            this.n = new android.widget.SearchView(context, attributeSet);
        } else {
            this.n = new android.widget.SearchView(context);
        }
        this.n.setOnQueryTextListener(aVar);
        addView(this.n);
    }

    public void b(CharSequence charSequence, boolean z) {
        b bVar;
        android.widget.SearchView searchView = this.n;
        if (searchView != null) {
            searchView.setQuery(charSequence, z);
        }
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(charSequence);
            if (!z || (bVar = this.m) == null) {
                return;
            }
            bVar.onQueryTextSubmit(charSequence.toString());
        }
    }

    public void setOnQueryTextListener(b bVar) {
        this.m = bVar;
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = null;
        c(context, attributeSet);
    }
}
