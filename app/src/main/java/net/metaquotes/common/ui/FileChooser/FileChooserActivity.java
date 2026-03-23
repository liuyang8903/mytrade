package net.metaquotes.common.ui.FileChooser;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import defpackage.gu1;
import defpackage.k21;
import defpackage.of1;
import java.io.File;
import net.metaquotes.common.ui.Toolbar;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class FileChooserActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {
    private int m = 0;
    private net.metaquotes.common.ui.FileChooser.a n;
    private gu1 o;
    private DrawerLayout p;
    private Toolbar q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            FileChooserActivity.this.o.i(i);
            FileChooserActivity.this.o.notifyDataSetChanged();
            FileChooserActivity fileChooserActivity = FileChooserActivity.this;
            fileChooserActivity.setTitle(fileChooserActivity.o.d());
            if (FileChooserActivity.this.n != null) {
                FileChooserActivity.this.n.c(FileChooserActivity.this.o.a(null));
            }
            if (FileChooserActivity.this.p != null) {
                FileChooserActivity.this.p.i();
            }
        }
    }

    private void d(String str) {
        Intent intent = new Intent();
        intent.setData(Uri.fromFile(new File(str)));
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.m > 0) {
            onItemClick(null, null, -1, -1L);
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.actionbar_back) {
            View findViewById = findViewById(R.id.drawer);
            DrawerLayout drawerLayout = this.p;
            if (drawerLayout == null || findViewById == null) {
                return;
            }
            if (drawerLayout.E(findViewById)) {
                this.p.i();
            } else {
                this.p.M(findViewById);
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (of1.j()) {
            setContentView(R.layout.fragment_file_chooser_wide);
        } else {
            requestWindowFeature(1);
            requestWindowFeature(10);
            setContentView(R.layout.fragment_file_chooser);
        }
        this.o = new gu1(this, R.layout.record_file_chooser);
        ListView listView = (ListView) findViewById(R.id.content_list);
        if (listView != null) {
            net.metaquotes.common.ui.FileChooser.a aVar = new net.metaquotes.common.ui.FileChooser.a(this, this.o.a(null));
            this.n = aVar;
            listView.setAdapter((ListAdapter) aVar);
            listView.setOnItemClickListener(this);
        }
        if (!of1.j()) {
            this.p = (DrawerLayout) findViewById(R.id.drawer_layout);
            Toolbar toolbar = (Toolbar) findViewById(R.id.tool_bar);
            this.q = toolbar;
            if (toolbar != null) {
                ImageView imageView = (ImageView) toolbar.findViewById(R.id.actionbar_back_icon);
                if (imageView != null) {
                    imageView.setImageDrawable(getResources().getDrawable(R.drawable.ic_navigation_drawer));
                }
                View findViewById = this.q.findViewById(R.id.actionbar_back);
                if (findViewById != null) {
                    findViewById.setClickable(true);
                    findViewById.setOnClickListener(this);
                }
            }
        }
        ListView listView2 = (ListView) findViewById(R.id.places_list);
        listView2.setAdapter((ListAdapter) this.o);
        listView2.setOnItemClickListener(new a());
        setTitle(this.o.d());
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        k21 item = this.n.getItem(i);
        if (item == null) {
            this.m = 0;
            this.n.c(this.o.a(null));
            setTitle(this.o.d());
        } else {
            this.m++;
            if (item.e != 1) {
                this.n.c(this.o.a(item));
            } else {
                d(item.b);
            }
            setTitle(item.a);
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        Toolbar toolbar = this.q;
        if (toolbar != null) {
            TextView textView = (TextView) toolbar.findViewById(R.id.left_title);
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(charSequence);
        }
    }
}
