package net.metaquotes.metatrader4.ui.widgets;

import android.content.Context;
import android.net.Uri;
import android.preference.RingtonePreference;
import android.util.AttributeSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class NotifyRingtonePreference extends RingtonePreference {
    private Uri m;

    public NotifyRingtonePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.preference.RingtonePreference
    protected Uri onRestoreRingtone() {
        return this.m;
    }

    public NotifyRingtonePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
