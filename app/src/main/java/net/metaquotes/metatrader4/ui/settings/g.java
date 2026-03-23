package net.metaquotes.metatrader4.ui.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.settings.e;
import net.metaquotes.metatrader4.ui.settings.g;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g implements e {
    private final Context a;

    g(Context context) {
        this.a = context;
    }

    public static /* synthetic */ void c(e.a aVar, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = -1;
            }
        }
        Settings.o("UI.Theme", i2);
        androidx.appcompat.app.b.L(i2);
        if (aVar != null) {
            aVar.a();
        }
    }

    private String d(Resources resources) {
        int o = androidx.appcompat.app.b.o();
        return o != 1 ? o != 2 ? resources.getString(R.string.settings_theme_system) : resources.getString(R.string.theme_dark) : resources.getString(R.string.theme_light);
    }

    public static void e() {
        androidx.appcompat.app.b.L(Settings.c("UI.Theme", -1));
    }

    @Override // net.metaquotes.metatrader4.ui.settings.e
    public void a(final e.a aVar) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: yo2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                g.c(e.a.this, dialogInterface, i);
            }
        };
        int c = Settings.c("UI.Theme", -1);
        int i = 1;
        if (c != 1) {
            i = 2;
            if (c != 2) {
                i = 0;
            }
        }
        new AlertDialog.Builder(this.a).setTitle(R.string.settings_choose_theme).setSingleChoiceItems(new String[]{this.a.getString(R.string.settings_theme_system), this.a.getString(R.string.settings_theme_light), this.a.getString(R.string.settings_theme_dark)}, i, onClickListener).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create().show();
    }

    @Override // net.metaquotes.metatrader4.ui.settings.e
    public View b(f fVar, View view, ViewGroup viewGroup) {
        View inflate = ((LayoutInflater) this.a.getSystemService("layout_inflater")).inflate(R.layout.record_settings_checkbox, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(R.id.title);
        TextView textView2 = (TextView) inflate.findViewById(R.id.hint);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.check);
        if (textView != null) {
            textView.setText(fVar.c());
        }
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        String d = d(this.a.getResources());
        if (d != null && textView2 != null) {
            textView2.setText(d);
        }
        return inflate;
    }
}
