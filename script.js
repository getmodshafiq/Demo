(() => {
  const pages = [...document.querySelectorAll('.page')];
  const navLinks = [...document.querySelectorAll('.nav-link')];
  const breadcrumb = document.getElementById('breadcrumbTitle');
  const sidebar = document.getElementById('sidebar');
  const toast = document.getElementById('toast');
  let toastTimer;

  function notify(message) {
    toast.textContent = message;
    toast.classList.add('show');
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => toast.classList.remove('show'), 2300);
  }

  function showPage(name) {
    const target = document.getElementById(`page-${name}`);
    if (!target) return;
    pages.forEach(page => page.classList.toggle('active-page', page === target));
    navLinks.forEach(link => link.classList.toggle('active', link.dataset.page === name));
    breadcrumb.textContent = name.toUpperCase();
    sidebar.classList.remove('open');
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  navLinks.forEach(link => link.addEventListener('click', () => showPage(link.dataset.page)));
  document.querySelectorAll('[data-go]').forEach(button => button.addEventListener('click', () => showPage(button.dataset.go)));
  document.getElementById('menuToggle').addEventListener('click', () => sidebar.classList.toggle('open'));
  document.getElementById('clockButton').addEventListener('click', () => notify(new Date().toLocaleTimeString()));

  const output = document.getElementById('terminalOutput');
  const form = document.getElementById('terminalForm');
  const input = document.getElementById('terminalInput');
  const commands = {
    help: 'Available demo commands: help, status, date, about, clear',
    status: 'GMS demo interface: ONLINE. No remote system checks are performed.',
    date: () => `Local browser time: ${new Date().toLocaleString()}`,
    about: 'GET MOD SHAFIQ — local front-end demo terminal.',
    clear: ''
  };
  form.addEventListener('submit', event => {
    event.preventDefault();
    const command = input.value.trim().toLowerCase();
    if (!command) return;
    const line = document.createElement('p');
    line.innerHTML = `<span class="green-text">gms@console:~$</span> ${escapeHtml(command)}`;
    output.appendChild(line);
    const response = commands[command];
    const result = document.createElement('p');
    result.className = 'muted';
    if (response === undefined) result.textContent = `Command not found: ${command}. Type help.`;
    else result.textContent = typeof response === 'function' ? response() : response;
    if (command === 'clear') output.innerHTML = '';
    else output.appendChild(result);
    input.value = '';
    output.scrollTop = output.scrollHeight;
  });
  document.getElementById('clearTerminal').addEventListener('click', () => {
    output.innerHTML = '<p class="muted">Terminal cleared. Type <b>help</b> to continue.</p>';
    input.focus();
  });

  document.querySelectorAll('[data-tool]').forEach(button => {
    button.addEventListener('click', () => notify(`${button.dataset.tool} selected — connect your workflow to activate it.`));
  });

  document.getElementById('scanToggle').addEventListener('change', event => {
    document.querySelector('.scanlines').style.display = event.target.checked ? '' : 'none';
  });
  document.getElementById('accentSelect').addEventListener('change', event => {
    document.body.classList.remove('accent-blue', 'accent-pink');
    if (event.target.value === 'blue') document.body.classList.add('accent-blue');
    if (event.target.value === 'pink') document.body.classList.add('accent-pink');
    notify(`Accent theme: ${event.target.options[event.target.selectedIndex].text}`);
  });
  document.getElementById('resetSettings').addEventListener('click', () => {
    document.getElementById('scanToggle').checked = true;
    document.querySelector('.scanlines').style.display = '';
    document.getElementById('accentSelect').value = 'green';
    document.body.classList.remove('accent-blue', 'accent-pink');
    notify('Default settings restored.');
  });

  function escapeHtml(value) {
    return value.replace(/[&<>"']/g, char => ({
      '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
    })[char]);
  }
})();