const API_BASE = "http://localhost:8082/api/health";

async function loadData() {
  const healthTable = document.querySelector("#healthTable tbody");
  const alertList = document.querySelector("#alertList");

  try {
    // Fetch health data
    const res1 = await fetch(`${API_BASE}/data`);
    const data = await res1.ok ? await res1.json() : [];

    // ✅ Use 'communityName' directly
    healthTable.innerHTML = data.map(d => `
      <tr>
        <td>${d.communityName || '-'}</td>
        <td>${d.temperature != null ? d.temperature.toFixed(1) : '-'}</td>
        <td>${d.humidity != null ? d.humidity.toFixed(1) : '-'}</td>
        <td>${d.ph != null ? d.ph.toFixed(2) : '-'}</td>
        <td>${d.risk || '-'}</td>
        <td>${d.disease || '-'}</td>
        <td>${d.timestamp ? new Date(d.timestamp).toLocaleString('en-IN') : '-'}</td>
      </tr>
    `).join('');

    // Fetch alerts
    const res2 = await fetch(`${API_BASE}/alerts`);
    const alerts = await res2.ok ? await res2.json() : [];

    // ✅ Use 'communityName' for alert village
    alertList.innerHTML = alerts.map(a => `
      <li>⚠️ ${a.message || '-'} (${a.severity || '-'}) — <strong>${a.communityName || '-'}</strong></li>
    `).join('');

  } catch (err) {
    console.error("Error fetching data", err);
    healthTable.innerHTML = `<tr><td colspan="7">Error fetching data</td></tr>`;
    alertList.innerHTML = `<li>Error fetching alerts</li>`;
  }
}

// Load data only on dashboard page
if (window.location.pathname.endsWith("dashboard.html")) {
  loadData();
}
