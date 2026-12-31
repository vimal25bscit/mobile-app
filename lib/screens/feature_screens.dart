import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';

class ProfileScreen extends StatefulWidget {
  const ProfileScreen({super.key});
  @override
  State<ProfileScreen> createState() => _ProfileScreenState();
}

class _ProfileScreenState extends State<ProfileScreen> {
  final _name = TextEditingController();
  final _phone = TextEditingController();
  final _blood = TextEditingController();
  final _address = TextEditingController();
  final _notes = TextEditingController();

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    final p = await SharedPreferences.getInstance();
    _name.text = p.getString('profile_name') ?? '';
    _phone.text = p.getString('profile_phone') ?? '';
    _blood.text = p.getString('profile_blood') ?? '';
    _address.text = p.getString('profile_address') ?? '';
    _notes.text = p.getString('profile_notes') ?? '';
  }

  Future<void> _save() async {
    final p = await SharedPreferences.getInstance();
    await p.setString('profile_name', _name.text.trim());
    await p.setString('profile_phone', _phone.text.trim());
    await p.setString('profile_blood', _blood.text.trim());
    await p.setString('profile_address', _address.text.trim());
    await p.setString('profile_notes', _notes.text.trim());
    if (mounted) {
      ScaffoldMessenger.of(context).showSnackBar(const SnackBar(content: Text('Profile saved')));
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('User Profile')),
      body: ListView(
        padding: const EdgeInsets.all(20),
        children: [
          TextField(controller: _name, decoration: const InputDecoration(labelText: 'Full Name', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _phone, decoration: const InputDecoration(labelText: 'Phone Number', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _blood, decoration: const InputDecoration(labelText: 'Blood Group', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _address, decoration: const InputDecoration(labelText: 'Home Address', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _notes, maxLines: 3, decoration: const InputDecoration(labelText: 'Accessibility / Medical Notes', border: OutlineInputBorder())),
          const SizedBox(height: 20),
          FilledButton(onPressed: _save, child: const Text('Save Profile')),
        ],
      ),
    );
  }
}

class AssessmentScreen extends StatefulWidget {
  const AssessmentScreen({super.key});
  @override
  State<AssessmentScreen> createState() => _AssessmentScreenState();
}

class _AssessmentScreenState extends State<AssessmentScreen> {
  bool _mobility = false, _hearing = false, _vision = false, _device = false, _meds = false;
  final _comm = TextEditingController();

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    final p = await SharedPreferences.getInstance();
    setState(() {
      _mobility = p.getBool('need_mobility') ?? false;
      _hearing = p.getBool('need_hearing') ?? false;
      _vision = p.getBool('need_vision') ?? false;
      _device = p.getBool('need_device') ?? false;
      _meds = p.getBool('need_meds') ?? false;
      _comm.text = p.getString('need_comm') ?? '';
    });
  }

  Future<void> _save() async {
    final p = await SharedPreferences.getInstance();
    await p.setBool('need_mobility', _mobility);
    await p.setBool('need_hearing', _hearing);
    await p.setBool('need_vision', _vision);
    await p.setBool('need_device', _device);
    await p.setBool('need_meds', _meds);
    await p.setString('need_comm', _comm.text.trim());
    if (mounted) {
      Navigator.push(context, MaterialPageRoute(builder: (_) => const EmergencyPlanScreen()));
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Accessibility Assessment')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          CheckboxListTile(title: const Text('Mobility assistance'), value: _mobility, onChanged: (v) => setState(() => _mobility = v ?? false)),
          CheckboxListTile(title: const Text('Hearing assistance'), value: _hearing, onChanged: (v) => setState(() => _hearing = v ?? false)),
          CheckboxListTile(title: const Text('Vision assistance'), value: _vision, onChanged: (v) => setState(() => _vision = v ?? false)),
          CheckboxListTile(title: const Text('Power-dependent medical device'), value: _device, onChanged: (v) => setState(() => _device = v ?? false)),
          CheckboxListTile(title: const Text('Critical daily medication'), value: _meds, onChanged: (v) => setState(() => _meds = v ?? false)),
          const SizedBox(height: 12),
          TextField(controller: _comm, decoration: const InputDecoration(labelText: 'Preferred Communication Method', border: OutlineInputBorder())),
          const SizedBox(height: 20),
          FilledButton(onPressed: _save, child: const Text('Save & Generate Plan')),
        ],
      ),
    );
  }
}

class EmergencyPlanScreen extends StatefulWidget {
  const EmergencyPlanScreen({super.key});
  @override
  State<EmergencyPlanScreen> createState() => _EmergencyPlanScreenState();
}

class _EmergencyPlanScreenState extends State<EmergencyPlanScreen> {
  String _plan = 'Loading...';

  @override
  void initState() {
    super.initState();
    _buildPlan();
  }

  Future<void> _buildPlan() async {
    final p = await SharedPreferences.getInstance();
    final name = (p.getString('profile_name') ?? '').isEmpty ? 'User' : p.getString('profile_name')!;
    final lines = <String>[
      'PERSONAL EMERGENCY PLAN — $name',
      'Blood Group: ${p.getString('profile_blood') ?? 'Not specified'}',
      'Address: ${p.getString('profile_address') ?? 'Not specified'}',
      '',
      'ACTION CHECKLIST:',
      if (p.getBool('need_mobility') ?? false) '• Mobility: Pre-arrange accessible exit & lift.',
      if (p.getBool('need_hearing') ?? false) '• Hearing: Enable flash/vibration alerts.',
      if (p.getBool('need_vision') ?? false) '• Vision: Label supplies with tactile markers.',
      if (p.getBool('need_device') ?? false) '• Power: Keep backup batteries charged.',
      if (p.getBool('need_meds') ?? false) '• Medication: Pack 7-day medication supply.',
      '• General: Keep a 72-hour go-bag ready.',
    ];
    if (mounted) setState(() => _plan = lines.join('\n'));
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Personal Emergency Plan')),
      body: Padding(
        padding: const EdgeInsets.all(20),
        child: Card(
          child: Padding(
            padding: const EdgeInsets.all(16),
            child: SelectableText(_plan, style: const TextStyle(fontSize: 15, height: 1.5)),
          ),
        ),
      ),
    );
  }
}

class ChecklistScreen extends StatefulWidget {
  final String title;
  final String prefsPrefix;
  const ChecklistScreen({super.key, required this.title, required this.prefsPrefix});
  @override
  State<ChecklistScreen> createState() => _ChecklistScreenState();
}

class _ChecklistScreenState extends State<ChecklistScreen> {
  final _items = const [
    '3-day supply of drinking water',
    'Non-perishable food & can opener',
    '7-day supply of critical medications',
    'First-aid kit & hygiene supplies',
    'Flashlight, whistle & spare batteries',
    'Charged power bank & cables',
    'Waterproof copies of IDs & contacts',
  ];
  List<bool> _checked = List.filled(7, false);

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    final p = await SharedPreferences.getInstance();
    setState(() {
      _checked = List.generate(_items.length, (i) => p.getBool('${widget.prefsPrefix}$i') ?? false);
    });
  }

  Future<void> _toggle(int i, bool val) async {
    final p = await SharedPreferences.getInstance();
    await p.setBool('${widget.prefsPrefix}$i', val);
    setState(() => _checked[i] = val);
  }

  @override
  Widget build(BuildContext context) {
    final done = _checked.where((e) => e).length;
    return Scaffold(
      appBar: AppBar(title: Text(widget.title)),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          LinearProgressIndicator(value: done / _items.length),
          const SizedBox(height: 8),
          Text('$done of ${_items.length} ready'),
          const SizedBox(height: 12),
          ...List.generate(_items.length, (i) => CheckboxListTile(
                title: Text(_items[i]),
                value: _checked[i],
                onChanged: (v) => _toggle(i, v ?? false),
              )),
        ],
      ),
    );
  }
}

class ContactsScreen extends StatefulWidget {
  const ContactsScreen({super.key});
  @override
  State<ContactsScreen> createState() => _ContactsScreenState();
}

class _ContactsScreenState extends State<ContactsScreen> {
  final _name = TextEditingController();
  final _phone = TextEditingController();
  List<String> _contacts = [];

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    final p = await SharedPreferences.getInstance();
    setState(() => _contacts = p.getStringList('contacts_list') ?? []);
  }

  Future<void> _add() async {
    if (_name.text.trim().isEmpty || _phone.text.trim().isEmpty) return;
    _contacts.add('${_name.text.trim()} — ${_phone.text.trim()}');
    final p = await SharedPreferences.getInstance();
    await p.setStringList('contacts_list', _contacts);
    _name.clear();
    _phone.clear();
    setState(() {});
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Emergency Contacts')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          TextField(controller: _name, decoration: const InputDecoration(labelText: 'Contact Name', border: OutlineInputBorder())),
          const SizedBox(height: 10),
          TextField(controller: _phone, decoration: const InputDecoration(labelText: 'Phone Number', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          FilledButton(onPressed: _add, child: const Text('Add Contact')),
          const SizedBox(height: 16),
          ..._contacts.asMap().entries.map((e) => Card(
                child: ListTile(
                  title: Text(e.value),
                  trailing: IconButton(
                    icon: const Icon(Icons.delete),
                    onPressed: () async {
                      _contacts.removeAt(e.key);
                      final p = await SharedPreferences.getInstance();
                      await p.setStringList('contacts_list', _contacts);
                      setState(() {});
                    },
                  ),
                ),
              )),
        ],
      ),
    );
  }
}

class MedicalScreen extends StatefulWidget {
  const MedicalScreen({super.key});
  @override
  State<MedicalScreen> createState() => _MedicalScreenState();
}

class _MedicalScreenState extends State<MedicalScreen> {
  final _allergies = TextEditingController();
  final _conditions = TextEditingController();
  final _meds = TextEditingController();

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    final p = await SharedPreferences.getInstance();
    _allergies.text = p.getString('med_allergies') ?? '';
    _conditions.text = p.getString('med_conditions') ?? '';
    _meds.text = p.getString('med_meds') ?? '';
  }

  Future<void> _save() async {
    final p = await SharedPreferences.getInstance();
    await p.setString('med_allergies', _allergies.text.trim());
    await p.setString('med_conditions', _conditions.text.trim());
    await p.setString('med_meds', _meds.text.trim());
    if (mounted) ScaffoldMessenger.of(context).showSnackBar(const SnackBar(content: Text('Medical details saved')));
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Medical Details & Allergies')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          TextField(controller: _allergies, decoration: const InputDecoration(labelText: 'Allergies', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _conditions, decoration: const InputDecoration(labelText: 'Medical Conditions', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _meds, decoration: const InputDecoration(labelText: 'Current Medications', border: OutlineInputBorder())),
          const SizedBox(height: 20),
          FilledButton(onPressed: _save, child: const Text('Save Medical Details')),
        ],
      ),
    );
  }
}

class MedicineScreen extends StatefulWidget {
  const MedicineScreen({super.key});
  @override
  State<MedicineScreen> createState() => _MedicineScreenState();
}

class _MedicineScreenState extends State<MedicineScreen> {
  final _name = TextEditingController();
  final _expiry = TextEditingController();
  List<String> _meds = [];

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    final p = await SharedPreferences.getInstance();
    setState(() => _meds = p.getStringList('medicines_list') ?? []);
  }

  Future<void> _add() async {
    if (_name.text.trim().isEmpty || _expiry.text.trim().isEmpty) return;
    _meds.add('${_name.text.trim()} (Exp: ${_expiry.text.trim()})');
    final p = await SharedPreferences.getInstance();
    await p.setStringList('medicines_list', _meds);
    _name.clear();
    _expiry.clear();
    setState(() {});
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Medicine List & Expiry')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          TextField(controller: _name, decoration: const InputDecoration(labelText: 'Medicine Name', border: OutlineInputBorder())),
          const SizedBox(height: 10),
          TextField(controller: _expiry, decoration: const InputDecoration(labelText: 'Expiry (YYYY-MM-DD)', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          FilledButton(onPressed: _add, child: const Text('Add Medicine')),
          const SizedBox(height: 16),
          ..._meds.map((m) => Card(child: ListTile(title: Text(m)))),
        ],
      ),
    );
  }
}

class CommunicationScreen extends StatefulWidget {
  const CommunicationScreen({super.key});
  @override
  State<CommunicationScreen> createState() => _CommunicationScreenState();
}

class _CommunicationScreenState extends State<CommunicationScreen> {
  String _display = 'I need assistance.';
  final _custom = TextEditingController();
  final _phrases = const [
    'I need medical assistance.',
    'I use a wheelchair and need accessible evacuation.',
    'I am Deaf / hard of hearing. Please write.',
    'I am blind / low vision. Please guide me.',
    'I need power for my medical device.',
  ];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Communication Support')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          Card(
            child: Padding(
              padding: const EdgeInsets.all(20),
              child: Text(_display, style: const TextStyle(fontSize: 22, fontWeight: FontWeight.bold, color: Color(0xFF1565C0))),
            ),
          ),
          const SizedBox(height: 12),
          TextField(controller: _custom, decoration: const InputDecoration(labelText: 'Custom Message', border: OutlineInputBorder())),
          const SizedBox(height: 10),
          FilledButton(
            onPressed: () {
              if (_custom.text.trim().isNotEmpty) setState(() => _display = _custom.text.trim());
            },
            child: const Text('Show Message'),
          ),
          const SizedBox(height: 16),
          ..._phrases.map((p) => Padding(
                padding: const EdgeInsets.only(bottom: 8),
                child: OutlinedButton(onPressed: () => setState(() => _display = p), child: Text(p)),
              )),
        ],
      ),
    );
  }
}

class CaregiverScreen extends StatefulWidget {
  const CaregiverScreen({super.key});
  @override
  State<CaregiverScreen> createState() => _CaregiverScreenState();
}

class _CaregiverScreenState extends State<CaregiverScreen> {
  final _name = TextEditingController();
  final _phone = TextEditingController();
  final _notes = TextEditingController();

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    final p = await SharedPreferences.getInstance();
    _name.text = p.getString('cg_name') ?? '';
    _phone.text = p.getString('cg_phone') ?? '';
    _notes.text = p.getString('cg_notes') ?? '';
  }

  Future<void> _save() async {
    final p = await SharedPreferences.getInstance();
    await p.setString('cg_name', _name.text.trim());
    await p.setString('cg_phone', _phone.text.trim());
    await p.setString('cg_notes', _notes.text.trim());
    if (mounted) ScaffoldMessenger.of(context).showSnackBar(const SnackBar(content: Text('Caregiver details saved')));
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Caregiver & Assistance')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          TextField(controller: _name, decoration: const InputDecoration(labelText: 'Caregiver Name', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _phone, decoration: const InputDecoration(labelText: 'Phone Number', border: OutlineInputBorder())),
          const SizedBox(height: 12),
          TextField(controller: _notes, maxLines: 3, decoration: const InputDecoration(labelText: 'Assistance Instructions', border: OutlineInputBorder())),
          const SizedBox(height: 20),
          FilledButton(onPressed: _save, child: const Text('Save Caregiver Details')),
        ],
      ),
    );
  }
}

class QuizScreen extends StatefulWidget {
  const QuizScreen({super.key});
  @override
  State<QuizScreen> createState() => _QuizScreenState();
}

class _QuizScreenState extends State<QuizScreen> {
  int _idx = 0, _score = 0;
  int? _selected;
  final _questions = const [
    ('How many days of supplies should a go-bag cover?', ['1 day', '3 days (72 hours)', '14 days'], 1),
    ('What should you NEVER use during a fire or earthquake?', ['Elevators', 'Ground exits', 'Ramps'], 0),
    ('How should wheelchair users respond during an earthquake?', ['Near windows', 'Lock brakes & cover head', 'Use elevator'], 1),
  ];

  @override
  Widget build(BuildContext context) {
    if (_idx >= _questions.length) {
      return Scaffold(
        appBar: AppBar(title: const Text('Disaster Awareness Quiz')),
        body: Center(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Text('Score: $_score / ${_questions.length}', style: const TextStyle(fontSize: 24, fontWeight: FontWeight.bold)),
              const SizedBox(height: 16),
              OutlinedButton(onPressed: () => setState(() { _idx = 0; _score = 0; _selected = null; }), child: const Text('Restart')),
            ],
          ),
        ),
      );
    }
    final q = _questions[_idx];
    return Scaffold(
      appBar: AppBar(title: const Text('Disaster Awareness Quiz')),
      body: Padding(
        padding: const EdgeInsets.all(20),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text('Question ${_idx + 1} of ${_questions.length}', style: const TextStyle(fontWeight: FontWeight.bold)),
            const SizedBox(height: 10),
            Text(q.$1, style: const TextStyle(fontSize: 18)),
            const SizedBox(height: 16),
            ...List.generate(q.$2.length, (i) => RadioListTile<int>(
                  title: Text(q.$2[i]),
                  value: i,
                  groupValue: _selected,
                  onChanged: (v) => setState(() => _selected = v),
                )),
            const SizedBox(height: 20),
            FilledButton(
              onPressed: () {
                if (_selected == null) return;
                if (_selected == q.$3) _score++;
                setState(() { _idx++; _selected = null; });
              },
              child: const Text('Next'),
            ),
          ],
        ),
      ),
    );
  }
}

class RemindersScreen extends StatefulWidget {
  const RemindersScreen({super.key});
  @override
  State<RemindersScreen> createState() => _RemindersScreenState();
}

class _RemindersScreenState extends State<RemindersScreen> {
  final _reminders = ['Check medicine expiry — Monthly', 'Test flashlight batteries — Every 3 months'];
  final _ctrl = TextEditingController();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Preparedness Reminders')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          TextField(controller: _ctrl, decoration: const InputDecoration(labelText: 'New Reminder', border: OutlineInputBorder())),
          const SizedBox(height: 10),
          FilledButton(
            onPressed: () {
              if (_ctrl.text.trim().isNotEmpty) {
                setState(() { _reminders.add(_ctrl.text.trim()); _ctrl.clear(); });
              }
            },
            child: const Text('Add Reminder'),
          ),
          const SizedBox(height: 16),
          ..._reminders.map((r) => Card(child: ListTile(title: Text(r)))),
        ],
      ),
    );
  }
}

class PersonalizedEvacScreen extends StatelessWidget {
  const PersonalizedEvacScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return const ChecklistScreen(title: 'Personalized Evacuation', prefsPrefix: 'pe_');
  }
}
