package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.wq1;
import java.util.Collection;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    String I(Context context);

    int L(Context context);

    boolean P();

    Collection V();

    Object X();

    void b0(long j);

    String d(Context context);

    Collection r();

    View s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, wq1 wq1Var);
}
